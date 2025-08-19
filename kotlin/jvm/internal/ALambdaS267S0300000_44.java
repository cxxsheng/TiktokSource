package kotlin.jvm.internal;

import X.AnonymousClass0320;
import X.AnonymousClass1938;
import X.C1554270qRK;
import X.C1744320vNr;
import X.C18I2;
import X.C18I4;
import X.C193D;
import X.C196Y;
import X.C21313518Mg;
import X.C21342318Xi;
import X.C21353718ai;
import X.C21401918iU;
import X.C21494218xN;
import X.C215235195a;
import X.C215306197t;
import X.C2198208cb;
import X.C2325511Fti;
import X.C817760Vvn;
import X.InterfaceC21326018Rb;
import X.InterfaceC21510018zv;
import X.InterfaceC944310aZW;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.BDASplashBlingRoundLayout;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ad.splash.parallax.SplashParallaxStyleView;
import com.ss.android.mannor.component.ugen.MannorUgenDelegate;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedbackItem;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedbackSceneInfo;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bullet.bridge.ad.RegisterVideoPlayTimeMethod;
import com.ss.android.ugc.aweme.commercialize.coupon.AdCouponUtils;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentCore;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.LokiV1CardController;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaRelativeVideoHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.GroupBookAIDoubleResponse;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ALambdaS267S0300000_44 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(C215306197t c215306197t, FeedbackItem feedbackItem, FeedbackSceneInfo feedbackSceneInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = c215306197t;
        this.l1 = feedbackItem;
        this.l0 = feedbackSceneInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(IComponentView iComponentView, LokiV1CardController lokiV1CardController, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = iComponentView;
        this.l2 = lokiV1CardController;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(SplashParallaxStyleView splashParallaxStyleView, C21353718ai c21353718ai, RelativeLayout relativeLayout, int i) {
        super(1);
        this.$t = i;
        this.l2 = splashParallaxStyleView;
        this.l1 = c21353718ai;
        this.l0 = relativeLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(AdCouponUtils adCouponUtils, IRoomState iRoomState, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = adCouponUtils;
        this.l1 = iRoomState;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(Ref.BooleanRef booleanRef, MannorUgenDelegate mannorUgenDelegate, CoroutineScope coroutineScope, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l2 = mannorUgenDelegate;
        this.l0 = coroutineScope;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS267S0300000_44(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.ObjectRef<String> objectRef, C2325511Fti c2325511Fti) {
        super(1);
        this.$t = c2325511Fti;
        this.l1 = intRef;
        this.l2 = intRef2;
        this.l0 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        ((Function1) aLambdaS267S0300000_44.l0).invoke(null);
        ((C1744320vNr) aLambdaS267S0300000_44.l2).LIZIZ("response is wrong", (HashMap) aLambdaS267S0300000_44.l1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C215306197t) aLambdaS267S0300000_44.l2).LJJZZI((FeedbackItem) aLambdaS267S0300000_44.l1, (FeedbackSceneInfo) aLambdaS267S0300000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C215306197t) aLambdaS267S0300000_44.l2).LJJZZI((FeedbackItem) aLambdaS267S0300000_44.l1, (FeedbackSceneInfo) aLambdaS267S0300000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        ((NormalAdButton) aLambdaS267S0300000_44.l0).setStrokeWidth(((Number) obj).floatValue());
        ((NormalAdButton) aLambdaS267S0300000_44.l0).setStrokeColor(C21342318Xi.LJIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((AwemeSplashMask) aLambdaS267S0300000_44.l2).getContext(), R.color.__res_0x7f06007e), ((AwemeSplashInfo.ClickArea) aLambdaS267S0300000_44.l1).getBorderColor()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        ((BDASplashBlingRoundLayout) aLambdaS267S0300000_44.l0).LIZJ(fFloatValue, C21342318Xi.LJIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((View) aLambdaS267S0300000_44.l2).getContext(), R.color.__res_0x7f06007e), ((AwemeSplashInfo.ClickArea) aLambdaS267S0300000_44.l1).getBorderColor()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) throws JSONException {
        IComponentView iComponentViewLJIIJ;
        ((Number) obj).longValue();
        RegisterVideoPlayTimeMethod registerVideoPlayTimeMethod = (RegisterVideoPlayTimeMethod) aLambdaS267S0300000_44.l2;
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) aLambdaS267S0300000_44.l0;
        long progress = ((InterfaceC21326018Rb) aLambdaS267S0300000_44.l1).getProgress();
        registerVideoPlayTimeMethod.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("progress_time", progress);
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            iComponentViewLJIIJ.sendEvent("reachShowTime", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) throws JSONException {
        IComponentView iComponentViewLJIIJ;
        ((Number) obj).longValue();
        RegisterVideoPlayTimeMethod registerVideoPlayTimeMethod = (RegisterVideoPlayTimeMethod) aLambdaS267S0300000_44.l2;
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) aLambdaS267S0300000_44.l0;
        long progress = ((InterfaceC21326018Rb) aLambdaS267S0300000_44.l1).getProgress();
        registerVideoPlayTimeMethod.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("progress_time", progress);
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            iComponentViewLJIIJ.sendEvent("reachShowTime", jSONObject);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        ((Ref.IntRef) aLambdaS267S0300000_44.l1).element = BuildConfig.VERSION_CODE;
        ((Ref.ObjectRef) aLambdaS267S0300000_44.l2).element = ((Throwable) obj).toString();
        ((C2325511Fti) aLambdaS267S0300000_44.l0).LIZLLL(((Ref.IntRef) aLambdaS267S0300000_44.l1).element, (String) ((Ref.ObjectRef) aLambdaS267S0300000_44.l2).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (((InterfaceC944310aZW) entry.getKey()).shouldLoad((C21401918iU) aLambdaS267S0300000_44.l1)) {
            ((Ref.IntRef) aLambdaS267S0300000_44.l0).element++;
            if (((AdFeedComponentCore) aLambdaS267S0300000_44.l2).LIZLLL.get(entry.getKey()) == null) {
                Object objInvoke = ((Function1) entry.getValue()).invoke((C21401918iU) aLambdaS267S0300000_44.l1);
                if (objInvoke != null) {
                    AdFeedComponentCore adFeedComponentCore = (AdFeedComponentCore) aLambdaS267S0300000_44.l2;
                    adFeedComponentCore.LIZLLL.put(entry.getKey(), objInvoke);
                    adFeedComponentCore.LJ.put(entry.getKey(), Boolean.TRUE);
                }
            } else {
                ((AdFeedComponentCore) aLambdaS267S0300000_44.l2).LJ.put(entry.getKey(), Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        View view;
        NewLiveRoomStruct newRoomStruct;
        C215235195a fill = (C215235195a) obj;
        Intrinsics.checkNotNullParameter(fill, "$this$fill");
        Object obj2 = (IComponentView) aLambdaS267S0300000_44.l1;
        if (obj2 instanceof View) {
            view = (View) obj2;
        } else {
            view = null;
        }
        ViewUtils.LIZLLL(view);
        fill.getClass();
        fill.LIZ = AnonymousClass1938.LJIIJJI(((LokiV1CardController) aLambdaS267S0300000_44.l2).a.getAweme());
        if (((Aweme) aLambdaS267S0300000_44.l0).isLive() && (newRoomStruct = ((Aweme) aLambdaS267S0300000_44.l0).getNewRoomStruct()) != null) {
            fill.LIZIZ = Long.valueOf(newRoomStruct.id);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        boolean z;
        Integer statusCode;
        Integer statusCode2;
        GroupBookAIDoubleResponse groupBookAIDoubleResponse = (GroupBookAIDoubleResponse) obj;
        ((C1744320vNr) aLambdaS267S0300000_44.l2).LIZ();
        ((Function1) aLambdaS267S0300000_44.l0).invoke(groupBookAIDoubleResponse);
        if (groupBookAIDoubleResponse != null && (statusCode2 = groupBookAIDoubleResponse.getStatusCode()) != null && statusCode2.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        Integer statusCode3 = null;
        if (z) {
            ((C1744320vNr) aLambdaS267S0300000_44.l2).LIZIZ(null, (HashMap) aLambdaS267S0300000_44.l1, true);
        } else {
            HashMap map = (HashMap) aLambdaS267S0300000_44.l1;
            if (groupBookAIDoubleResponse != null) {
                statusCode = groupBookAIDoubleResponse.getStatusCode();
            } else {
                statusCode = null;
            }
            map.put("error_code", String.valueOf(statusCode));
            C1744320vNr c1744320vNr = (C1744320vNr) aLambdaS267S0300000_44.l2;
            HashMap map2 = (HashMap) aLambdaS267S0300000_44.l1;
            if (groupBookAIDoubleResponse != null) {
                statusCode3 = groupBookAIDoubleResponse.getStatusCode();
            }
            c1744320vNr.LIZIZ(String.valueOf(statusCode3), map2, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        ImageView it = (ImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C2198208cb.LIZIZ(((SplashParallaxStyleView) aLambdaS267S0300000_44.l2).getContext(), 52.0f), (int) C2198208cb.LIZIZ(((SplashParallaxStyleView) aLambdaS267S0300000_44.l2).getContext(), 52.0f));
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(it, layoutParams);
        it.setAlpha(((C21353718ai) aLambdaS267S0300000_44.l1).LJIILL);
        ((RelativeLayout) aLambdaS267S0300000_44.l0).addView(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) throws JSONException {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        AdCouponUtils adCouponUtils = (AdCouponUtils) aLambdaS267S0300000_44.l2;
        IRoomState iRoomState = (IRoomState) aLambdaS267S0300000_44.l1;
        Context context = (Context) aLambdaS267S0300000_44.l0;
        adCouponUtils.getClass();
        if (iRoomState.getExtra().getBoolean("EXTRA_BOOL_ROOM_HAS_COMMERCE")) {
            Uri.Builder builderAppendQueryParameter = Uri.parse("sslocal://webcast_inroom_eclive/").buildUpon().appendQueryParameter("room_id", iRoomState.getRoomId());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("params_version", 1);
            jSONObject.put("jump_schema", "sslocal://ec_live_list/");
            String string = builderAppendQueryParameter.appendQueryParameter("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1554270qRK c1554270qRK = new C1554270qRK();
            c1554270qRK.LJIJ(string);
            AdRouterTaskFactoryServiceImpl.LJIILIIL().LIZIZ(c1554270qRK.LIZ, context).execute();
        } else {
            PoiLiveServiceDelegate.LJIL().openLiveLifeGrouponPage(MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS267S0300000_44.l0;
            XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(C18I2.class);
            ArrayList arrayList = (ArrayList) aLambdaS267S0300000_44.l1;
            C18I2 c18i2 = (C18I2) xBaseModelCreateModel;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((AnonymousClass0320) it.next()).LIZIZ());
            }
            c18i2.setUriList(arrayList2);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            int i = C21313518Mg.LIZ;
            C21313518Mg.LIZ(6, ((C18I4) aLambdaS267S0300000_44.l2).getScene(), null);
        } else {
            int i2 = C21313518Mg.LIZ;
            String scene = ((C18I4) aLambdaS267S0300000_44.l2).getScene();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload error ");
            sb.append(baseResponse);
            C21313518Mg.LIZ(5, scene, StringBuilderCache.release(sb));
            CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS267S0300000_44.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("upload error ");
            sb2.append(baseResponse);
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb2), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) {
        Context context;
        if (((Number) obj).intValue() == 0) {
            final C215306197t c215306197t = (C215306197t) aLambdaS267S0300000_44.l2;
            FeedbackItem feedbackItem = (FeedbackItem) aLambdaS267S0300000_44.l1;
            FeedbackSceneInfo feedbackSceneInfo = (FeedbackSceneInfo) aLambdaS267S0300000_44.l0;
            c215306197t.M = true;
            c215306197t.LJJLIL(false);
            C193D.LIZLLL(c215306197t.a.getAweme());
            if (feedbackItem.isPositive() == 1) {
                c215306197t.LJJZZIII(true);
                if (feedbackSceneInfo != null) {
                    ValueAnimator valueAnimatorLIZ = C193D.LIZ(c215306197t.LJJLIIIJJIZ(), C817760Vvn.LIZJ(R.dimen.__res_0x7f070710), 0, (long) (feedbackSceneInfo.getPopUpDuration() * 1000));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new AnimatorListenerAdapter() { // from class: X.197v
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c215306197t.LJJLIL(false);
                        }
                    });
                    valueAnimatorLIZ.start();
                }
            } else {
                C196Y.LIZIZ.LJIJ(c215306197t.a.getAweme(), c215306197t.a.getEventType());
                c215306197t.LJJZZIII(false);
            }
        } else {
            FrameLayout frameLayoutLJJLIIIJJIZ = ((C215306197t) aLambdaS267S0300000_44.l2).LJJLIIIJJIZ();
            if (frameLayoutLJJLIIIJJIZ != null && (context = frameLayoutLJJLIIIJJIZ.getContext()) != null) {
                DmtToast.makeNegativeToast(context, R.string.__res_0x7f116154).show();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS267S0300000_44 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS267S0300000_44.invoke$13(kotlin.jvm.internal.ALambdaS267S0300000_44, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS267S0300000_44 aLambdaS267S0300000_44, Object obj) throws JSONException {
        int showButtonColorSeconds;
        Integer numValueOf;
        int showButtonSeconds;
        Integer numValueOf2;
        Object trackUrlList;
        long jLongValue = ((Number) obj).longValue();
        boolean z = false;
        if (!((Ref.BooleanRef) aLambdaS267S0300000_44.l1).element) {
            TemplateData templateData = ((MannorUgenDelegate) aLambdaS267S0300000_44.l2).LJI;
            if (templateData == null) {
                showButtonSeconds = 5;
            } else {
                showButtonSeconds = templateData.getShowButtonSeconds();
            }
            if (jLongValue > showButtonSeconds * 1000) {
                ((Ref.BooleanRef) aLambdaS267S0300000_44.l1).element = true;
                MannorUgenDelegate mannorUgenDelegate = (MannorUgenDelegate) aLambdaS267S0300000_44.l2;
                InterfaceC21510018zv interfaceC21510018zv = mannorUgenDelegate.LIZLLL;
                if (interfaceC21510018zv != null) {
                    IComponentView iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ();
                    if (iComponentViewLJIIJ != null) {
                        iComponentViewLJIIJ.setVisible(true);
                    }
                    IComponentView iComponentViewLJIIJ2 = interfaceC21510018zv.LJIIJ();
                    if (iComponentViewLJIIJ2 != null) {
                        iComponentViewLJIIJ2.triggerUGViewFunc("card_container", null);
                    }
                }
                TemplateData templateData2 = mannorUgenDelegate.LJI;
                if (templateData2 != null && templateData2.getTemplateType() == 0 && mannorUgenDelegate.LJ.LIZ()) {
                    mannorUgenDelegate.LIZ("action_button_type0");
                } else {
                    TemplateData templateData3 = mannorUgenDelegate.LJI;
                    if (templateData3 != null && templateData3.getTemplateType() == 2) {
                        TemplateData templateData4 = mannorUgenDelegate.LJI;
                        if (templateData4 == null) {
                            numValueOf2 = null;
                        } else {
                            numValueOf2 = Integer.valueOf(templateData4.getTemplateType());
                        }
                        mannorUgenDelegate.LIZ(Intrinsics.stringPlus("action_button_type", numValueOf2));
                    }
                }
                C21494218xN c21494218xN = new C21494218xN();
                c21494218xN.LIZ(mannorUgenDelegate.LIZ.LJIILL.LIZIZ);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tag", "draw_ad");
                jSONObject.put("label", "othershow");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("refer", "button");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("sub_refer", "button_lynx");
                jSONObject3.put("ad_rit", 28001);
                jSONObject3.put("pricing_type", 1);
                jSONObject3.put("business_type", "feed_ad");
                jSONObject2.put("ad_extra_data", jSONObject3);
                jSONObject.put("extParam", jSONObject2);
                jSONObject.put("track_label", "othershow");
                TemplateData templateData5 = mannorUgenDelegate.LJI;
                if (templateData5 == null) {
                    trackUrlList = null;
                } else {
                    trackUrlList = templateData5.getTrackUrlList();
                }
                jSONObject.put("track_url_list", trackUrlList);
                c21494218xN.LIZJ(jSONObject);
            }
        }
        TemplateData templateData6 = ((MannorUgenDelegate) aLambdaS267S0300000_44.l2).LJI;
        if (templateData6 == null) {
            showButtonColorSeconds = 7;
        } else {
            showButtonColorSeconds = templateData6.getShowButtonColorSeconds();
        }
        if (jLongValue > showButtonColorSeconds * 1000) {
            TemplateData templateData7 = ((MannorUgenDelegate) aLambdaS267S0300000_44.l2).LJI;
            if (templateData7 != null && templateData7.getTemplateType() == 2) {
                z = true;
            }
            if (!z && !((MannorUgenDelegate) aLambdaS267S0300000_44.l2).LJ.LIZ() && !Intrinsics.areEqual(((MannorUgenDelegate) aLambdaS267S0300000_44.l2).LJ.LIZ, "download_active")) {
                MannorUgenDelegate mannorUgenDelegate2 = (MannorUgenDelegate) aLambdaS267S0300000_44.l2;
                mannorUgenDelegate2.LJ.LJIIIIZZ = true;
                TemplateData templateData8 = mannorUgenDelegate2.LJI;
                if (templateData8 == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(templateData8.getTemplateType());
                }
                mannorUgenDelegate2.LIZ(Intrinsics.stringPlus("action_button_type", numValueOf));
                CoroutineScopeKt.cancel$default((CoroutineScope) aLambdaS267S0300000_44.l0, "all jobs done", null, 2, null);
            } else {
                CoroutineScopeKt.cancel$default((CoroutineScope) aLambdaS267S0300000_44.l0, "all jobs done", null, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS267S0300000_44(Function1 function1, Function1<? super GroupBookAIDoubleResponse, Unit> function12, C1744320vNr c1744320vNr, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = c1744320vNr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(C21401918iU c21401918iU, Ref.IntRef intRef, AdFeedComponentCore adFeedComponentCore, int i) {
        super(1);
        this.$t = i;
        this.l1 = c21401918iU;
        this.l0 = intRef;
        this.l2 = adFeedComponentCore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(BDASplashBlingRoundLayout bDASplashBlingRoundLayout, AwemeSplashInfo.ClickArea clickArea, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = bDASplashBlingRoundLayout;
        this.l1 = clickArea;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS267S0300000_44(CompletionBlock completionBlock, CompletionBlock<C18I2> completionBlock2, C18I4 c18i4, ArrayList<AnonymousClass0320> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l0 = completionBlock;
        this.l2 = completionBlock2;
        this.l1 = c18i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(NormalAdButton normalAdButton, AwemeSplashInfo.ClickArea clickArea, AwemeSplashMask awemeSplashMask, int i) {
        super(1);
        this.$t = i;
        this.l0 = normalAdButton;
        this.l1 = clickArea;
        this.l2 = awemeSplashMask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS267S0300000_44(C1744320vNr c1744320vNr, C1744320vNr c1744320vNr2, Function1<? super GroupBookAIDoubleResponse, Unit> function1, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = c1744320vNr;
        this.l0 = c1744320vNr2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS267S0300000_44(RegisterVideoPlayTimeMethod registerVideoPlayTimeMethod, InterfaceC21510018zv interfaceC21510018zv, InterfaceC21326018Rb interfaceC21326018Rb, int i) {
        super(1);
        this.$t = i;
        this.l2 = registerVideoPlayTimeMethod;
        this.l0 = interfaceC21510018zv;
        this.l1 = interfaceC21326018Rb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS267S0300000_44(XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper, XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper2, Aweme aweme, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = xiGuaRelativeVideoHelper;
        this.l0 = xiGuaRelativeVideoHelper2;
        this.l1 = aweme;
    }
}
