package com.ss.android.ugc.aweme.autoretry;

import X.C0TLM;
import X.C0TQ4;
import X.C0TX3;
import X.C2268221DjV;
import X.C534990Krm;
import X.C718490S0e;
import X.C718500S0f;
import X.C749650TMa;
import X.C753210TZs;
import X.C753250TZw;
import X.InterfaceC428000Gjb;
import X.InterfaceC679930Qey;
import Y.ACallableS396S0100000_9;
import Y.AContinuationS298S0200000_9;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.ReportModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS175S0400000_18;
import kotlin.jvm.internal.ALambdaS73S0500000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class CancelPublishDialog implements PublishCallback {
    public static final C753250TZw Companion = new Object() { // from class: X.0TZw
    };
    public final Map<String, Function2<PublishModel, Boolean, Unit>> cancelCallbacks;
    public final Lazy handler$delegate;
    public final boolean isPublishPreview;
    public InterfaceC679930Qey loadingDialog;
    public InterfaceC428000Gjb optionDialog;
    public final String publishId;

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Option {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Option[] $VALUES;
        public static final Option Cancel;
        public static final Option Edit;
        public static final Option SaveDraft;
        public final int title;

        public static EnumEntries<Option> getEntries() {
            return $ENTRIES;
        }

        public final int getTitle() {
            return this.title;
        }

        @Override // java.lang.Enum
        public String toString() {
            return C534990Krm.LIZ(this.title);
        }

        public static Option[] values() {
            return (Option[]) $VALUES.clone();
        }

        static {
            Option option = new Option("SaveDraft", 0, R.string.__res_0x7f110795);
            SaveDraft = option;
            Option option2 = new Option("Edit", 1, R.string.__res_0x7f110794);
            Edit = option2;
            Option option3 = new Option("Cancel", 2, R.string.__res_0x7f110793);
            Cancel = option3;
            Option[] optionArr = {option, option2, option3};
            $VALUES = optionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(optionArr);
        }

        public static Option valueOf(String str) {
            return (Option) Enum.valueOf(Option.class, str);
        }

        public Option(String str, int i, int i2) {
            this.title = i2;
        }
    }

    public final String getPublishId() {
        return this.publishId;
    }

    public final boolean isPublishPreview() {
        return this.isPublishPreview;
    }

    public final void dismiss() {
        dismissLoading();
        InterfaceC428000Gjb interfaceC428000Gjb = this.optionDialog;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
    }

    public final void dismissLoading() {
        InterfaceC679930Qey interfaceC679930Qey = this.loadingDialog;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        this.loadingDialog = null;
    }

    public final boolean isShowing() {
        InterfaceC428000Gjb interfaceC428000Gjb = this.optionDialog;
        if (interfaceC428000Gjb == null || !interfaceC428000Gjb.isShowing()) {
            return false;
        }
        return true;
    }

    public final String currentPublishCreationId() {
        PublishModel publishModel;
        BaseShortVideoContext editModel;
        EditContextModel editContextModel;
        String creationId;
        if (this.publishId != null && (publishModel = getPublishModel()) != null && (editModel = publishModel.getEditModel()) != null && (editContextModel = editModel.getEditContextModel()) != null && (creationId = editContextModel.getCreationId()) != null) {
            return creationId;
        }
        return PublishScheduler.getCurrentPublishCreationId();
    }

    public final PublishModel getPublishModel() {
        Object creationId;
        String str = this.publishId;
        if (str != null) {
            return PublishScheduler.getPublishModel(str);
        }
        String currentPublishCreationId = PublishScheduler.getCurrentPublishCreationId();
        Iterator<T> it = PublishScheduler.getAllPublishModel().iterator();
        while (true) {
            creationId = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            PublishModel publishModel = (PublishModel) next;
            if (publishModel != null) {
                creationId = publishModel.getCreationId();
            }
            if (Intrinsics.areEqual(creationId, currentPublishCreationId)) {
                creationId = next;
                break;
            }
        }
        return (PublishModel) creationId;
    }

    @JvmStatic
    public static final CancelPublishDialog get(String str) {
        Companion.getClass();
        return new CancelPublishDialog(str);
    }

    public CancelPublishDialog(String str) {
        boolean z;
        String publishPreviewAid;
        this.publishId = str;
        PublishModel publishModel = getPublishModel();
        if (publishModel != null && (publishPreviewAid = publishModel.getPublishPreviewAid()) != null && publishPreviewAid.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        this.isPublishPreview = !z;
        this.cancelCallbacks = new LinkedHashMap();
        this.handler$delegate = LazyKt__LazyJVMKt.lazy((CancelPublishDialog$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.autoretry.CancelPublishDialog$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CancelPublishDialog$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void show(Activity activity) {
        BaseShortVideoContext editModel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC428000Gjb interfaceC428000Gjb = this.optionDialog;
        if (interfaceC428000Gjb != null && interfaceC428000Gjb.isShowing()) {
            return;
        }
        PublishModel publishModel = getPublishModel();
        if (publishModel != null) {
            editModel = publishModel.getEditModel();
        } else {
            editModel = null;
        }
        if (editModel instanceof VideoPublishEditModel) {
            if (((VideoPublishEditModel) editModel).isFromAppletPublish.booleanValue()) {
                return;
            }
        } else if ((editModel instanceof CreationData) && ((CreationData) editModel).getMiddleVideoModel().isFromAppletPublish()) {
            return;
        }
        showImpl(activity, editModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult endResult, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onFinish(this, endResult, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    public final void navToEdit(Activity activity, PublishModel publishModel) {
        ImageAlbumData imageAlbumDataLJJL;
        EditReportModel editReportModel;
        List<ImageEditBean> imageAlbumItems;
        AwemeDraft draft = publishModel.getDraft();
        if (draft == null || ((imageAlbumDataLJJL = draft.LJJL()) != null && (imageAlbumItems = imageAlbumDataLJJL.getImageAlbumItems()) != null && imageAlbumItems.size() == 1)) {
            Task.callInBackground(new ACallableS396S0100000_9(publishModel, 0)).continueWith(new AContinuationS298S0200000_9(draft, activity, 2), Task.UI_THREAD_EXECUTOR);
            return;
        }
        ReportModel report = draft.LJJIJ().getReport();
        if ((report instanceof EditReportModel) && (editReportModel = (EditReportModel) report) != null) {
            editReportModel.setPublishNoLanding(false);
        }
        C2268221DjV.LIZ().LJJLL();
        C0TQ4.LIZ.LIZIZ(activity, draft, new DraftLoadFrom(5, true), null, null);
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.0TZt] */
    public final void showImpl(Activity activity, final BaseShortVideoContext baseShortVideoContext) {
        String creationId;
        boolean z;
        Object objInvoke;
        int iIntValue;
        boolean z2;
        Object objInvoke2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (baseShortVideoContext != null) {
            creationId = baseShortVideoContext.getDraftPrimaryKey();
        } else {
            creationId = null;
        }
        if (baseShortVideoContext instanceof CreationData) {
            creationId = baseShortVideoContext.getEditContextModel().getCreationId();
        }
        C2268221DjV.LIZ().LJJIIZ();
        AwemeDraft awemeDraftQueryDraft = DraftServiceOld.LIZ.queryDraft(creationId);
        if (awemeDraftQueryDraft == null || ((Number) AwemeDraftExtension.LJFF(4, awemeDraftQueryDraft).getFirst()).intValue() != 0 || awemeDraftQueryDraft.LJJIJIL() == 1060) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f110798);
        Integer numValueOf2 = Integer.valueOf(R.string.__res_0x7f110790);
        Option[] optionArr = {Option.Edit, Option.SaveDraft, Option.Cancel};
        ArrayList arrayList = new ArrayList(3);
        int i = 0;
        int i2 = 0;
        do {
            Option option = optionArr[i2];
            int i3 = i + 1;
            String strLIZ = C534990Krm.LIZ(option.getTitle());
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            AFLambdaS316S0000000_18 aFLambdaS316S0000000_18 = AFLambdaS316S0000000_18.get$arr$(27);
            if (z) {
                objInvoke = aFLambdaS316S0000000_18.invoke();
            } else {
                objInvoke = null;
            }
            Integer num = (Integer) objInvoke;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.color.__res_0x7f0603a3;
            }
            Integer numValueOf3 = Integer.valueOf(iIntValue);
            if (i == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            AFLambdaS316S0000000_18 aFLambdaS316S0000000_182 = AFLambdaS316S0000000_18.get$arr$(28);
            if (z2) {
                objInvoke2 = aFLambdaS316S0000000_182.invoke();
            } else {
                objInvoke2 = null;
            }
            arrayList.add(new C718500S0f(strLIZ, numValueOf3, (Typeface) objInvoke2, new ALambdaS73S0500000_18(this, activity, option, baseShortVideoContext, booleanRef, 1), 1));
            i2++;
            i = i3;
        } while (i2 < 3);
        InterfaceC428000Gjb interfaceC428000GjbLIZ = C718490S0e.LIZ(activity, numValueOf, numValueOf2, arrayList, new DialogInterface.OnDismissListener() { // from class: X.0TZt
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                if (!booleanRef.element) {
                    AutoRetryMob.LIZJ("continue_publish", this.currentPublishCreationId(), this.isPublishPreview(), baseShortVideoContext);
                }
                this.optionDialog = null;
            }
        });
        interfaceC428000GjbLIZ.show();
        this.optionDialog = interfaceC428000GjbLIZ;
    }

    public final void onOptionClicked(Activity activity, Option option, BaseShortVideoContext baseShortVideoContext) {
        String str;
        String strCurrentPublishCreationId = currentPublishCreationId();
        if (strCurrentPublishCreationId.length() == 0) {
            return;
        }
        AutoRetryInfo autoRetryInfoLIZJ = AutoRetryController.LIZJ(strCurrentPublishCreationId);
        if (autoRetryInfoLIZJ != null) {
            autoRetryInfoLIZJ.getCurrentAutoRetriedCount();
        }
        int i = C753210TZs.LIZ[option.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "click_continue_publish_btn";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                creativeStyleProgressBuilder.LIZ.LIZLLL = true;
                creativeStyleProgressBuilder.LIZ.LIZJ = C534990Krm.LIZ(R.string.__res_0x7f11854f);
                InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1009, creativeStyleProgressBuilder);
                interfaceC679930QeyLIZ.show();
                this.loadingDialog = interfaceC679930QeyLIZ;
                cancel$default(this, strCurrentPublishCreationId, 0L, new ALambdaS175S0400000_18(Stopwatch.createStarted(), baseShortVideoContext, this, activity, 3), 2, null);
                str = "re_edit";
            }
        } else {
            cancel$default(this, strCurrentPublishCreationId, 0L, new ALambdaS955S0100000_18(baseShortVideoContext, 0), 2, null);
            str = "cancel_publish";
        }
        AutoRetryMob.LIZJ(str, strCurrentPublishCreationId, this.isPublishPreview, baseShortVideoContext);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
        Function2<PublishModel, Boolean, Unit> function2Remove;
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(model, "model");
        if (Intrinsics.areEqual("publish_cancel_finish", stage) && (state instanceof C0TLM) && (function2Remove = this.cancelCallbacks.remove(model.getCreationId())) != null) {
            function2Remove.invoke(model, Boolean.valueOf(((C0TLM) state).LIZ instanceof C0TX3));
        }
    }

    public static void cancel$default(final CancelPublishDialog cancelPublishDialog, final String str, long j, Function2 function2, int i, Object obj) {
        String creationId;
        if ((i & 2) != 0) {
            j = 60000;
        }
        if ((i & 4) == 0 && function2 != null) {
            cancelPublishDialog.cancelCallbacks.put(str, function2);
            if (j > 0) {
                ((Handler) cancelPublishDialog.handler$delegate.getValue()).postDelayed(new Runnable() { // from class: X.0TZu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function2<PublishModel, Boolean, Unit> function2Remove = this.a.cancelCallbacks.remove(str);
                        if (function2Remove != null) {
                            function2Remove.invoke(null, Boolean.FALSE);
                        }
                    }
                }, j);
            }
        } else {
            cancelPublishDialog.getClass();
        }
        AutoRetryController.LJIIIIZZ(null);
        String currentPublishCreationId = PublishScheduler.getCurrentPublishCreationId();
        PublishModel publishModel = cancelPublishDialog.getPublishModel();
        if (publishModel != null) {
            creationId = publishModel.getCreationId();
        } else {
            creationId = null;
        }
        PublishScheduler.cancelAndRemovePublish(str, Intrinsics.areEqual(currentPublishCreationId, creationId));
        C749650TMa.LIZ.getClass();
        C749650TMa.LJIIJ(null);
    }
}
