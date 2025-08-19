package com.ss.android.ugc.aweme.shortvideo.cocreate;

import X.C1DRD;
import X.InterfaceC430510Gne;
import Y.ACListenerS0S0410000_9;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS538S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.cocreate.api.CoSettingsFetcher;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditActivity;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageResult;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSettingDataStruct;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreatorUtil;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class CoCreateModuleNew {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final CoCreateMobParam LJ;
    public final InterfaceC430510Gne LJFF;
    public final int LJI;
    public final Context LJII;
    public final CoSettingsFetcher LJIIIIZZ;
    public CommonItemView LJIIIZ;
    public CoSettingDataStruct LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public Function1<? super Boolean, Unit> LJIILIIL;

    public final void LIZLLL() {
        CommonItemView commonItemView = this.LJIIIZ;
        if (commonItemView == null) {
            return;
        }
        UIUtils.setViewVisibility(commonItemView, 8);
        Function1<? super Boolean, Unit> function1 = this.LJIILIIL;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        this.LJIIL = true;
    }

    public final void LJI() {
        CommonItemView commonItemView = this.LJIIIZ;
        if (commonItemView != null && !this.LJIIL) {
            UIUtils.setViewVisibility(commonItemView, 0);
            Function1<? super Boolean, Unit> function1 = this.LJIILIIL;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        }
    }

    public final void LJIIL() {
        CoSettingDataStruct coSettingDataStruct = this.LJIIJ;
        if (coSettingDataStruct == null || !LIZ(coSettingDataStruct)) {
            return;
        }
        this.LJIIL = false;
        LJI();
    }

    public final void LIZIZ() {
        if (SettingsManager.getInstance().getIntValue("enable_cocreator_with_star_atlas_mission", 0) != 0) {
            LJIIIIZZ();
            return;
        }
        CommonItemView commonItemView = this.LJIIIZ;
        if (commonItemView == null) {
            return;
        }
        LJI();
        commonItemView.setAlpha(0.5f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS16S0200000_2(commonItemView, this, 1041));
        PublishModel publishModel = this.LJFF.getPublishModel();
        if (publishModel != null) {
            publishModel.setCoCreatorModel(null);
        }
        LJII(null);
    }

    public final void LJIIIIZZ() {
        CommonItemView commonItemView;
        CoSettingDataStruct coSettingDataStruct;
        int iLIZLLL;
        PublishModel publishModel;
        List<CoCreatorModel> coCreatorModel;
        if (this.LJIIJJI || (commonItemView = this.LJIIIZ) == null || (coSettingDataStruct = this.LJIIJ) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh, isFromEdit = ");
        sb.append(this.LIZJ);
        sb.append(", isImageMode = ");
        sb.append(this.LIZLLL);
        sb.append(", entryStatus = ");
        sb.append(coSettingDataStruct.LJ());
        sb.append(", certStatus = ");
        sb.append(coSettingDataStruct.LIZLLL());
        CoCreatorUtil.LIZLLL(StringBuilderCache.release(sb));
        this.LJIIJ = coSettingDataStruct;
        List<CoCreatorModel> coCreatorModel2 = null;
        if (!LIZ(coSettingDataStruct)) {
            UIUtils.setViewVisibility(commonItemView, 8);
            Function1<? super Boolean, Unit> function1 = this.LJIILIIL;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            PublishModel publishModel2 = this.LJFF.getPublishModel();
            if (publishModel2 != null) {
                publishModel2.setCoCreatorModel(null);
            }
        } else {
            LJI();
            if (this.LIZJ) {
                commonItemView.setAlpha(0.5f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS40S0100000_2(this, 3880));
            } else {
                if (this.LIZLLL) {
                    iLIZLLL = coSettingDataStruct.LIZ();
                } else {
                    iLIZLLL = coSettingDataStruct.LIZLLL();
                }
                if (iLIZLLL == 0) {
                    commonItemView.setAlpha(0.5f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS16S0200000_2(coSettingDataStruct, this, 1042));
                    PublishModel publishModel3 = this.LJFF.getPublishModel();
                    if (publishModel3 != null) {
                        publishModel3.setCoCreatorModel(null);
                    }
                } else {
                    PublishModel publishModel4 = this.LJFF.getPublishModel();
                    if ((publishModel4 == null || publishModel4.getCoCreatorModel() == null) && (publishModel = this.LJFF.getPublishModel()) != null) {
                        publishModel.setCoCreatorModel(new ArrayList());
                    }
                    PublishModel publishModel5 = this.LJFF.getPublishModel();
                    if (publishModel5 != null) {
                        coCreatorModel = publishModel5.getCoCreatorModel();
                    } else {
                        coCreatorModel = null;
                    }
                    LIZJ(coCreatorModel, coSettingDataStruct, false);
                }
            }
        }
        PublishModel publishModel6 = this.LJFF.getPublishModel();
        if (publishModel6 != null) {
            coCreatorModel2 = publishModel6.getCoCreatorModel();
        }
        LJII(coCreatorModel2);
    }

    public final boolean LIZ(CoSettingDataStruct coSettingDataStruct) {
        int iLJ;
        if (this.LIZLLL) {
            iLJ = coSettingDataStruct.LIZIZ();
        } else {
            iLJ = coSettingDataStruct.LJ();
        }
        if (iLJ == 0) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(List<CoCreatorModel> coModels) {
        Intrinsics.checkNotNullParameter(coModels, "coModels");
        CoSettingDataStruct coSettingDataStruct = this.LJIIJ;
        if (coSettingDataStruct == null) {
            return;
        }
        LJI();
        PublishModel publishModel = this.LJFF.getPublishModel();
        if (publishModel != null) {
            publishModel.setCoCreatorModel(null);
        }
        LIZJ(coModels, coSettingDataStruct, true);
        LJII(coModels);
    }

    public final void LJII(List<CoCreatorModel> list) {
        int size;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size > 0) {
            CommonItemView commonItemView = this.LJIIIZ;
            if (commonItemView != null) {
                commonItemView.LJIILJJIL(R.drawable.__res_0x7f08345e, this.LJII.getString(R.string.__res_0x7f11156c, Integer.valueOf(size + 1)));
            }
        } else {
            CommonItemView commonItemView2 = this.LJIIIZ;
            if (commonItemView2 != null) {
                commonItemView2.LJIILJJIL(R.drawable.__res_0x7f08345e, "");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetDesc, coCreatorModels = ");
        sb.append(CoCreatorUtil.LIZJ(list));
        CoCreatorUtil.LIZLLL(StringBuilderCache.release(sb));
    }

    public final void LJIIIZ(CoSettingDataStruct coSettingDataStruct) {
        int iLIZLLL;
        boolean z;
        this.LJIIJ = coSettingDataStruct;
        LJIIIIZZ();
        boolean zLIZ = LIZ(coSettingDataStruct);
        if (this.LIZLLL) {
            iLIZLLL = coSettingDataStruct.LIZ();
        } else {
            iLIZLLL = coSettingDataStruct.LIZLLL();
        }
        if (iLIZLLL == 0) {
            z = false;
        } else {
            z = true;
        }
        if (!(z & zLIZ)) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity instanceof CoCreatorEditActivity) {
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = "本功能暂不可用";
                c1drd.LIZIZ("我知道了", new ACListenerS538S0100000_9(currentActivity, 7));
                CreativeStyleDialogFactory.LIZ(currentActivity, 1807, c1drd).show();
            }
        }
    }

    public final void LJFF(Intent intent) {
        List<CoCreatorModel> selectedResult;
        int size;
        List<CoCreatorModel> coCreatorModel;
        List<CoCreatorModel> coCreatorModel2;
        ICoCreatorEditActivityLauncher$PageResult iCoCreatorEditActivityLauncher$PageResult;
        List<CoCreatorModel> coCreatorModel3;
        PublishModel publishModel = this.LJFF.getPublishModel();
        if (publishModel != null && (coCreatorModel3 = publishModel.getCoCreatorModel()) != null) {
            coCreatorModel3.clear();
        }
        CoCreatorEditActivity.o.LIZ.getClass();
        List<CoCreatorModel> coCreatorModel4 = null;
        if (intent != null && (iCoCreatorEditActivityLauncher$PageResult = (ICoCreatorEditActivityLauncher$PageResult) intent.getParcelableExtra("param_content")) != null) {
            selectedResult = iCoCreatorEditActivityLauncher$PageResult.getSelectedResult();
        } else {
            selectedResult = null;
        }
        if (selectedResult != null && !selectedResult.isEmpty()) {
            PublishModel publishModel2 = this.LJFF.getPublishModel();
            if (publishModel2 != null && (coCreatorModel2 = publishModel2.getCoCreatorModel()) != null) {
                coCreatorModel2.addAll(selectedResult);
            }
            PublishModel publishModel3 = this.LJFF.getPublishModel();
            if (publishModel3 != null) {
                publishModel3.setCoCreatorEdited(Boolean.TRUE);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult, result = ");
        if (selectedResult != null) {
            size = selectedResult.size();
        } else {
            size = 0;
        }
        sb.append(size);
        CoCreatorUtil.LIZLLL(StringBuilderCache.release(sb));
        CreativeStyleToastFactory.LIZLLL(this.LJII, "已保存设置", CreativeStyleToastFactory.ToastScene.PUBLISH);
        PublishModel publishModel4 = this.LJFF.getPublishModel();
        if (publishModel4 != null) {
            coCreatorModel = publishModel4.getCoCreatorModel();
        } else {
            coCreatorModel = null;
        }
        LJII(coCreatorModel);
        CoSettingDataStruct coSettingDataStruct = this.LJIIJ;
        if (coSettingDataStruct != null) {
            PublishModel publishModel5 = this.LJFF.getPublishModel();
            if (publishModel5 != null) {
                coCreatorModel4 = publishModel5.getCoCreatorModel();
            }
            LIZJ(coCreatorModel4, coSettingDataStruct, false);
        }
    }

    public final void LJIIJJI(List<CoCreatorModel> list, CoSettingDataStruct coSettingDataStruct) {
        List<CoCreatorModel> coCreatorModel;
        if (this.LJIIIZ == null) {
            return;
        }
        this.LJIIJ = coSettingDataStruct;
        PublishModel publishModel = this.LJFF.getPublishModel();
        if (publishModel == null || publishModel.isCoCreatorEdited() == null) {
            PublishModel publishModel2 = this.LJFF.getPublishModel();
            if (publishModel2 != null) {
                publishModel2.setCoCreatorModel(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
            }
            PublishModel publishModel3 = this.LJFF.getPublishModel();
            if (publishModel3 != null) {
                publishModel3.setCoCreatorEdited(Boolean.TRUE);
            }
        }
        PublishModel publishModel4 = this.LJFF.getPublishModel();
        if (publishModel4 != null && (coCreatorModel = publishModel4.getCoCreatorModel()) != null) {
            list = coCreatorModel;
        }
        LIZJ(list, coSettingDataStruct, false);
        LJII(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(CommonItemView coCreateSettingItem, ImportVideoInfo importVideoInfo) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(coCreateSettingItem, "coCreateSettingItem");
        this.LJIIIZ = coCreateSettingItem;
        this.LJIIJ = this.LJIIIIZZ.LIZJ();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        boolean z = true;
        if (importVideoInfo != null) {
            try {
                String description = importVideoInfo.getDescription();
                if (description == null) {
                    description = "";
                }
                JSONObject jSONObjectOptJSONObject = new JSONObject(description).optJSONObject("data");
                T t2 = str;
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("room_id");
                    t2 = str;
                    if (strOptString != null) {
                        t2 = strOptString;
                    }
                }
                objectRef.element = t2;
                this.LJIIJJI = true;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.coc.coc1", "inent1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        if (((CharSequence) objectRef.element).length() <= 0) {
            z = false;
        }
        if (z) {
            LifecycleOwnerKt.getLifecycleScope(this.LIZIZ).launchWhenResumed(new CoCreateModuleNew$initEntry$2(this, objectRef, null));
        } else {
            this.LJIIJJI = false;
            LifecycleOwnerKt.getLifecycleScope(this.LIZIZ).launchWhenResumed(new CoCreateModuleNew$initEntry$3(this, null));
        }
        LJIIIIZZ();
    }

    public final void LIZJ(List<CoCreatorModel> list, CoSettingDataStruct coSettingDataStruct, boolean z) {
        CommonItemView commonItemView = this.LJIIIZ;
        if (commonItemView == null) {
            return;
        }
        commonItemView.setAlpha(1.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS0S0410000_9(commonItemView, this, z, list, coSettingDataStruct, 1));
    }

    public /* synthetic */ CoCreateModuleNew(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, boolean z, boolean z2, CoCreateMobParam coCreateMobParam, InterfaceC430510Gne interfaceC430510Gne) {
        this(fragmentActivity, fragmentActivity2, z, z2, coCreateMobParam, interfaceC430510Gne, 10);
    }

    public CoCreateModuleNew(FragmentActivity activity, LifecycleOwner lifecycleOwner, boolean z, boolean z2, CoCreateMobParam mobParam, InterfaceC430510Gne delegate, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = mobParam;
        this.LJFF = delegate;
        this.LJI = i;
        this.LJII = activity;
        this.LJIIIIZZ = new CoSettingsFetcher();
    }
}
