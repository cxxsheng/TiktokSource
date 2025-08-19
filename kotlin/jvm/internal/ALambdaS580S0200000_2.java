package kotlin.jvm.internal;

import X.C054V;
import X.C054W;
import X.C05MV;
import X.C05Q0;
import X.C1104404Dn;
import X.C1261604pv;
import X.C158S;
import X.C1848820y6P;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1867500yaX;
import X.C20460614v3;
import X.C20461814vF;
import X.C826900WPd;
import X.InterfaceC559030LpS;
import Y.AConsumerS90S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.view.CommonBottomDialog;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.im.PlayDebugEntranceGame;
import com.bytedance.android.gamecp.host_api.im.PlayPanelUrl;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.ChatCleanStorageActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.view.FoldGuideAdapter;
import com.ss.android.ugc.aweme.notification.foldsetting.FoldNoticeSettingAdapter;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.shortvideo.payment.PreviewTimeAdapter;
import com.ss.android.ugc.aweme.shortvideo.payment.PriceSettingPanelFragment;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import com.ss.android.ugc.awemepushapi.dynamic.PushDynamicImageData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.dynamic.DynamicDialogFragment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class ALambdaS580S0200000_2 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS580S0200000_2(PlayDebugEntranceGame playDebugEntranceGame, C05MV c05mv, int i) {
        super(2);
        this.$t = i;
        this.l0 = playDebugEntranceGame;
        this.l1 = c05mv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS580S0200000_2(PlayPanelUrl playPanelUrl, C05MV c05mv, int i) {
        super(2);
        this.$t = i;
        this.l0 = playPanelUrl;
        this.l1 = c05mv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS580S0200000_2(NoticeFoldStruct noticeFoldStruct, FoldNoticeSettingAdapter foldNoticeSettingAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = noticeFoldStruct;
        this.l1 = foldNoticeSettingAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS580S0200000_2(PushDynamicImageData pushDynamicImageData, DuxImageView duxImageView, int i) {
        super(2);
        this.$t = i;
        this.l0 = pushDynamicImageData;
        this.l1 = duxImageView;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS580S0200000_2(ChatCleanStorageActivity chatCleanStorageActivity, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l1 = chatCleanStorageActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS580S0200000_2(Ref.LongRef longRef, CountDownLatch countDownLatch, int i) {
        super(2);
        this.$t = i;
        this.l1 = longRef;
        this.l0 = countDownLatch;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((Runnable) aLambdaS580S0200000_2.l1).run();
        } else {
            DuxToast.showText((FragmentActivity) aLambdaS580S0200000_2.l0, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        List list = (List) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(list, "list");
        ((Ref.LongRef) aLambdaS580S0200000_2.l1).element = jLongValue;
        ((CountDownLatch) aLambdaS580S0200000_2.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((Runnable) aLambdaS580S0200000_2.l1).run();
        } else {
            DuxToast.showText((FragmentActivity) aLambdaS580S0200000_2.l0, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS580S0200000_2(PreviewTimeAdapter previewTimeAdapter, PreviewTimeAdapter previewTimeAdapter2, Function1<? super Integer, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = previewTimeAdapter;
        this.l0 = previewTimeAdapter2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        String str = ((PlayPanelUrl) aLambdaS580S0200000_2.l0).url;
        if (!StringsKt__StringsKt.isBlank(str)) {
            HostProxy.getHostService().getActionHandleService().handle(((C05MV) aLambdaS580S0200000_2.l1).getContext(), str);
        } else {
            ToastUtil.LIZIZ("出错了", 0);
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        String text = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(text, "text");
        List<Integer> list = ((PreviewTimeAdapter) aLambdaS580S0200000_2.l1).e;
        if (list != null) {
            ((Function1) aLambdaS580S0200000_2.l0).invoke(Integer.valueOf(list.get(iIntValue).intValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        List list = (List) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(list, "list");
        ((ChatCleanStorageActivity) aLambdaS580S0200000_2.l1).c4("initData", list);
        ((ChatCleanStorageActivity) aLambdaS580S0200000_2.l1).Z3(jLongValue);
        ChatCleanStorageActivity chatCleanStorageActivity = (ChatCleanStorageActivity) aLambdaS580S0200000_2.l1;
        chatCleanStorageActivity.r = true;
        chatCleanStorageActivity.d4((Bundle) aLambdaS580S0200000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function1) aLambdaS580S0200000_2.l0).invoke(Boolean.valueOf(((DuxCheckBox) aLambdaS580S0200000_2.l1).isChecked()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        ((Activity) aLambdaS580S0200000_2.l0).setResult(0, (Intent) aLambdaS580S0200000_2.l1);
        ((Activity) aLambdaS580S0200000_2.l0).finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS580S0200000_2(Runnable runnable, FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l1 = runnable;
        this.l0 = fragmentActivity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        String s = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(s, "s");
        Object obj3 = ((ArrayList) aLambdaS580S0200000_2.l0).get(iIntValue);
        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
        String str = (String) obj3;
        EditText editText = ((PriceSettingPanelFragment) aLambdaS580S0200000_2.l1).getEditText();
        if (editText != null) {
            editText.setText(str);
        }
        EditText editText2 = ((PriceSettingPanelFragment) aLambdaS580S0200000_2.l1).getEditText();
        if (editText2 != null) {
            editText2.setSelection(str.length());
        }
        PriceSettingPanelFragment priceSettingPanelFragment = (PriceSettingPanelFragment) aLambdaS580S0200000_2.l1;
        priceSettingPanelFragment.contentType = "recommend";
        DuxTextView submitButton = priceSettingPanelFragment.getSubmitButton();
        if (submitButton != null) {
            submitButton.performClick();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        String strLIZIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1848820y6P c1848820y6P = ((FoldGuideAdapter) aLambdaS580S0200000_2.l1).a.get(((Number) obj2).intValue());
        if (c1848820y6P != null && (strLIZIZ = c1848820y6P.LIZIZ()) != null) {
            FoldGuideAdapter foldGuideAdapter = (FoldGuideAdapter) aLambdaS580S0200000_2.l1;
            Function0 function0 = (Function0) aLambdaS580S0200000_2.l0;
            long jLongValue = 0;
            if (zBooleanValue) {
                Set<Long> set = foldGuideAdapter.b;
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZIZ);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                }
                set.add(Long.valueOf(jLongValue));
            } else {
                Set<Long> set2 = foldGuideAdapter.b;
                Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZIZ);
                if (longOrNull2 != null) {
                    jLongValue = longOrNull2.longValue();
                }
                set2.remove(Long.valueOf(jLongValue));
            }
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS580S0200000_2(FoldGuideAdapter foldGuideAdapter, FoldGuideAdapter foldGuideAdapter2, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = foldGuideAdapter;
        this.l0 = foldGuideAdapter2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        Drawable colorDrawable = (Drawable) obj2;
        ArrayList arrayListLIZ = C05Q0.LIZ((PushDynamicImageData) aLambdaS580S0200000_2.l0);
        int iIntValue = ((Number) arrayListLIZ.get(0)).intValue();
        int iIntValue2 = ((Number) arrayListLIZ.get(1)).intValue();
        ArrayList<Float> radius = ((PushDynamicImageData) aLambdaS580S0200000_2.l0).getRadius();
        if (radius == null) {
            radius = new ArrayList<>();
        }
        if (colorDrawable == null) {
            colorDrawable = new ColorDrawable(0);
        }
        ArrayList<Float> radius2 = ((PushDynamicImageData) aLambdaS580S0200000_2.l0).getRadius();
        if (radius2 != null && !radius2.isEmpty()) {
            ((DuxImageView) aLambdaS580S0200000_2.l1).setTag(R.id.u8t, ((PushDynamicImageData) aLambdaS580S0200000_2.l0).getRadius());
            DuxImageView duxImageView = (DuxImageView) aLambdaS580S0200000_2.l1;
            DynamicDialogFragment.Companion.getClass();
            duxImageView.setImageBitmap(C1104404Dn.LIZ(colorDrawable, iIntValue, iIntValue2, radius, DynamicDialogFragment.renderScale));
        } else {
            ((DuxImageView) aLambdaS580S0200000_2.l1).setImageBitmap(C1104404Dn.LIZ(colorDrawable, iIntValue, iIntValue2, new ArrayList(), 0.0f));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fold_type", C1867500yaX.LIZIZ(((NoticeFoldStruct) aLambdaS580S0200000_2.l0).LIZIZ()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(((NoticeFoldStruct) aLambdaS580S0200000_2.l0).LIZJ());
            jSONObject.put("fold_groups", jSONArray);
            final FoldNoticeSettingAdapter foldNoticeSettingAdapter = (FoldNoticeSettingAdapter) aLambdaS580S0200000_2.l1;
            final Runnable runnable = new Runnable() { // from class: X.05IN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    if (zBooleanValue2) {
                        string = foldNoticeSettingAdapter.b.getString(R.string.__res_0x7f110bb9);
                    } else {
                        string = foldNoticeSettingAdapter.b.getString(R.string.__res_0x7f110b3f);
                    }
                    Intrinsics.checkNotNull(string);
                    C1745020vOz.LIZJ(foldNoticeSettingAdapter.b, string, 12);
                }
            };
            Observable<C20461814vF> observableObserveOn = C158S.b.dispatchActionByFoldNotice("fold", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final NoticeFoldStruct noticeFoldStruct = (NoticeFoldStruct) aLambdaS580S0200000_2.l0;
            final FoldNoticeSettingAdapter foldNoticeSettingAdapter2 = (FoldNoticeSettingAdapter) aLambdaS580S0200000_2.l1;
            observableObserveOn.subscribe(new AConsumerS90S0100000_2((Function1) new Function1<C20461814vF, Unit>() { // from class: com.ss.android.ugc.aweme.notification.foldsetting.FoldNoticeSettingAdapter$itemClickListener$1$1$res$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C20461814vF c20461814vF) {
                    List<Integer> listLJ;
                    int i;
                    C20461814vF c20461814vF2 = c20461814vF;
                    if (c20461814vF2.LIZJ() == 0) {
                        String str = "";
                        if (c20461814vF2.LJ() != null && (listLJ = c20461814vF2.LJ()) != null && !listLJ.isEmpty()) {
                            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                            if (zBooleanValue2) {
                                i = 3;
                            } else {
                                i = 2;
                            }
                            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                            c1849320y7D.LJIL(i, "is_fold");
                            String name = noticeFoldStruct.getName();
                            if (name != null) {
                                str = name;
                            }
                            c1849320y7D.LJJIFFI("account_type", str);
                            C1866710yZG.LJFF("notice_popup_exit", c1849320y7D.builder());
                            runnable.run();
                        } else {
                            if (!zBooleanValue2) {
                                NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
                                C20460614v3.LIZ(noticeFoldStruct.LIZJ());
                            }
                            Function1<? super NoticeFoldStruct, Unit> function1 = foldNoticeSettingAdapter2.d;
                            if (function1 != null) {
                                function1.invoke(noticeFoldStruct);
                            }
                            C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D2.LJIL(!zBooleanValue2 ? 1 : 0, "is_fold");
                            String name2 = noticeFoldStruct.getName();
                            if (name2 != null) {
                                str = name2;
                            }
                            c1849320y7D2.LJJIFFI("account_type", str);
                            C1866710yZG.LJFF("notice_popup_exit", c1849320y7D2.builder());
                        }
                    } else {
                        runnable.run();
                    }
                    return Unit.INSTANCE;
                }
            }, 93), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(runnable, 306), 93));
        } else {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(!zBooleanValue2 ? 1 : 0, "is_fold");
            String name = ((NoticeFoldStruct) aLambdaS580S0200000_2.l0).getName();
            if (name == null) {
                name = "";
            }
            c1849320y7D.LJJIFFI("account_type", name);
            C1866710yZG.LJFF("notice_popup_exit", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS580S0200000_2(Function1 function1, Function1<? super Boolean, Unit> function12, DuxCheckBox duxCheckBox) {
        super(2);
        this.$t = duxCheckBox;
        this.l0 = function1;
        this.l1 = function12;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS580S0200000_2 aLambdaS580S0200000_2, Object obj, Object obj2) {
        PlayPanelUrl playPanelUrl;
        String str;
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        List<PlayPanelUrl> list = ((PlayDebugEntranceGame) aLambdaS580S0200000_2.l0).panelUrl;
        if (list != null && list.size() == 0) {
            ToastUtil.LIZIZ("无对应玩法", 0);
            dialog.dismiss();
        } else {
            List<PlayPanelUrl> list2 = ((PlayDebugEntranceGame) aLambdaS580S0200000_2.l0).panelUrl;
            if (list2 != null && list2.size() == 1) {
                List<PlayPanelUrl> list3 = ((PlayDebugEntranceGame) aLambdaS580S0200000_2.l0).panelUrl;
                if (list3 != null && (playPanelUrl = (PlayPanelUrl) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null && (str = playPanelUrl.url) != null && !StringsKt__StringsKt.isBlank(str)) {
                    HostProxy.getHostService().getActionHandleService().handle(((C05MV) aLambdaS580S0200000_2.l1).getContext(), str);
                } else {
                    ToastUtil.LIZIZ("出错了", 0);
                }
            } else {
                C05MV c05mv = (C05MV) aLambdaS580S0200000_2.l1;
                List<PlayPanelUrl> list4 = ((PlayDebugEntranceGame) aLambdaS580S0200000_2.l0).panelUrl;
                c05mv.getClass();
                Context context = c05mv.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C054W c054w = new C054W(context);
                if (list4 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list4) {
                        if (!StringsKt__StringsKt.isBlank(((PlayPanelUrl) obj3).url)) {
                            arrayList.add(obj3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        PlayPanelUrl playPanelUrl2 = (PlayPanelUrl) it.next();
                        String itemText = playPanelUrl2.playName;
                        ALambdaS580S0200000_2 aLambdaS580S0200000_22 = new ALambdaS580S0200000_2(playPanelUrl2, c05mv, 0);
                        Intrinsics.checkNotNullParameter(itemText, "itemText");
                        c054w.LIZIZ.LIZIZ.add(new C1261604pv(itemText, aLambdaS580S0200000_22));
                    }
                }
                AFLambdaS415S0000000_2 listener = AFLambdaS415S0000000_2.get$arr$(2);
                Intrinsics.checkNotNullParameter(listener, "listener");
                c054w.LIZIZ.LIZJ = new C1261604pv(new SpannableString(C826900WPd.LJIIJ(R.string.__res_0x7f113465)), listener);
                int iLIZJ = C826900WPd.LIZJ(R.color.__res_0x7f060cc5);
                C054V c054v = c054w.LIZIZ;
                c054v.LIZLLL = iLIZJ;
                c054v.LJII = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonBottomDialog(c054w.LIZ, c054w.LIZIZ));
            }
            dialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS580S0200000_2(Activity activity, Intent intent, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS580S0200000_2(ArrayList arrayList, ArrayList<String> arrayList2, PriceSettingPanelFragment priceSettingPanelFragment) {
        super(2);
        this.$t = priceSettingPanelFragment;
        this.l0 = arrayList;
        this.l1 = arrayList2;
    }
}
