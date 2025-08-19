package kotlin.jvm.internal;

import X.C15HG;
import X.C15HU;
import X.C15HV;
import X.C15HW;
import X.C16LP;
import X.C16LR;
import X.C1821506y2;
import X.InterfaceC1259104pW;
import X.InterfaceC1788906sm;
import X.InterfaceC1848730y6G;
import X.InterfaceC1848750y6I;
import X.InterfaceC20691615rD;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMShareContactType;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMSharePostscriptConfig;
import com.bytedance.android.livehostapi.business.shareinter.LiveIMShareTitleWithConListConfig;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.bridge.ShareAwemeIMMethod;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.share.group.CreateGroupShareQrCodeDialog;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.trade.goods.aheadload.AheadLoadLynxManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ALambdaS118S0400000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS118S0400000_42 aLambdaS118S0400000_42, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            ((ShareAwemeIMMethod) aLambdaS118S0400000_42.l3).LIZJ((C16LP) aLambdaS118S0400000_42.l2, iMUser, (Aweme) aLambdaS118S0400000_42.l0, (CompletionBlock) aLambdaS118S0400000_42.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS118S0400000_42 aLambdaS118S0400000_42, Object obj) {
        if (C15HG.LIZ()) {
            final IMPushBannerManager iMPushBannerManager = (IMPushBannerManager) aLambdaS118S0400000_42.l3;
            final C15HU c15hu = (C15HU) aLambdaS118S0400000_42.l1;
            final C15HW c15hw = (C15HW) aLambdaS118S0400000_42.l2;
            final C15HV c15hv = (C15HV) aLambdaS118S0400000_42.l0;
            iMPushBannerManager.LJIIIZ(new Runnable() { // from class: X.15HT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    iMPushBannerManager.LJI(c15hu, true, c15hw, c15hv);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS118S0400000_42 aLambdaS118S0400000_42, Object obj) {
        DecorateQrChannel decorateQrChannel = (DecorateQrChannel) aLambdaS118S0400000_42.l0;
        CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog = (CreateGroupShareQrCodeDialog) aLambdaS118S0400000_42.l3;
        ShareQrcodeConfig shareQrcodeConfig = createGroupShareQrCodeDialog.config;
        Context context = createGroupShareQrCodeDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        decorateQrChannel.LJ(shareQrcodeConfig, (Bitmap) obj, context, ((CreateGroupShareQrCodeDialog) aLambdaS118S0400000_42.l3).config.LJIILIIL, new ALambdaS236S0300000_13((Function1) aLambdaS118S0400000_42.l2, (Function1<? super DecorateQrChannel, Unit>) aLambdaS118S0400000_42.l0, (DecorateQrChannel) aLambdaS118S0400000_42.l1, (Function1<? super DecorateQrChannel, Unit>) 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS118S0400000_42 aLambdaS118S0400000_42, Object obj) {
        AheadLoadLynxManager aheadLoadLynxManager = (AheadLoadLynxManager) aLambdaS118S0400000_42.l3;
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS118S0400000_42.l1;
        Map map = (Map) aLambdaS118S0400000_42.l0;
        Map map2 = (Map) aLambdaS118S0400000_42.l2;
        aheadLoadLynxManager.getClass();
        for (Map.Entry<String, DitoNode> entry : map.entrySet()) {
            aheadLoadLynxManager.LIZIZ(ditoViewModel, entry, ((ArrayList) aheadLoadLynxManager.LJIIJJI).indexOf(entry.getKey()));
        }
        for (Map.Entry<String, DitoNode> entry2 : map2.entrySet()) {
            aheadLoadLynxManager.LIZIZ(ditoViewModel, entry2, ((ArrayList) aheadLoadLynxManager.LJIIL).indexOf(entry2.getKey()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.15rA] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS118S0400000_42 aLambdaS118S0400000_42, Object obj) {
        Fragment lifecycleFragment;
        Dialog dialog;
        InterfaceC1788906sm interfaceC1788906sm;
        Fragment lifecycleFragment2;
        InterfaceC1788906sm interfaceC1788906sm2;
        ShareParams shareParams = (ShareParams) obj;
        if (shareParams != null) {
            ((C1821506y2) aLambdaS118S0400000_42.l3).LJIIL = new HashMap(shareParams.getLiveCommonShareParams());
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
            Object obj2 = null;
            if (iLiveShareService != null) {
                final C1821506y2 c1821506y2 = (C1821506y2) aLambdaS118S0400000_42.l3;
                Activity activity = (Activity) aLambdaS118S0400000_42.l1;
                ViewGroup viewGroup = (ViewGroup) aLambdaS118S0400000_42.l0;
                c1821506y2.getClass();
                LiveIMShareTitleWithConListConfig.Builder builder = new LiveIMShareTitleWithConListConfig.Builder(activity);
                builder.LIZIZ = viewGroup;
                WeakReference<InterfaceC1788906sm> weakReferenceLIZLLL = c1821506y2.LIZJ.LIZLLL();
                if (weakReferenceLIZLLL != null && (interfaceC1788906sm2 = weakReferenceLIZLLL.get()) != null) {
                    lifecycleFragment2 = interfaceC1788906sm2.getLifecycleFragment();
                } else {
                    lifecycleFragment2 = null;
                }
                builder.setFragment(lifecycleFragment2);
                builder.LIZLLL = true;
                builder.LJ = shareParams;
                builder.LJII = new Object() { // from class: X.15rA
                };
                builder.LJIIIIZZ = true;
                InterfaceC20691615rD interfaceC20691615rD = new InterfaceC20691615rD() { // from class: X.06yA
                    @Override // X.InterfaceC20691615rD
                    public final void LIZIZ() {
                        ALogger.i("MoreMixSharePanel", "onScrollStateChanged");
                    }

                    @Override // X.InterfaceC20691615rD
                    public final void LIZLLL() {
                        ALogger.i("MoreMixSharePanel", "onItemVisible");
                    }

                    @Override // X.InterfaceC20691615rD
                    public final void onCancelClick() {
                        ALogger.i("MoreMixSharePanel", "onCancelClick");
                    }

                    @Override // X.InterfaceC20691615rD
                    public final void LIZJ() {
                        ALogger.i("MoreMixSharePanel", "onContactVisible");
                        ViewGroup viewGroup2 = c1821506y2.LJIIJ;
                        if (viewGroup2 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
                        }
                    }

                    @Override // X.InterfaceC20691615rD
                    public final void LJ(LiveIMShareContactType itemType, InterfaceC1821606y3 interfaceC1821606y3) {
                        Intrinsics.checkNotNullParameter(itemType, "itemType");
                        c1821506y2.getClass();
                        C1821506y2.LJIIL(itemType, interfaceC1821606y3, false);
                    }

                    @Override // X.InterfaceC20691615rD
                    public final void LIZ(LiveIMShareContactType itemType, InterfaceC1821606y3 interfaceC1821606y3) {
                        C1821506y2 c1821506y22;
                        ViewGroup viewGroup2;
                        Intrinsics.checkNotNullParameter(itemType, "itemType");
                        ALogger.i("MoreMixSharePanel", "onItemClick");
                        ViewGroup viewGroup3 = c1821506y2.LJI;
                        int bottom = 0;
                        if ((viewGroup3 == null || LayoutParamExtensionsKt.LJII(viewGroup3) == 0) && (viewGroup2 = (c1821506y22 = c1821506y2).LJI) != null) {
                            ViewGroup viewGroup4 = c1821506y22.LJFF;
                            if (viewGroup4 != null) {
                                bottom = viewGroup4.getBottom();
                            }
                            LayoutParamExtensionsKt.LJIILJJIL(bottom, viewGroup2);
                        }
                        c1821506y2.getClass();
                        C1821506y2.LJIIL(itemType, interfaceC1821606y3, true);
                    }
                };
                InterfaceC1848730y6G interfaceC1848730y6G = new InterfaceC1848730y6G() { // from class: X.06yG
                    @Override // X.InterfaceC1848730y6G
                    public final void LIZ(List contractList) throws JSONException {
                        Intrinsics.checkNotNullParameter(contractList, "contractList");
                        c1821506y2.LJIILJJIL(contractList);
                        c1821506y2.LJIILL();
                    }

                    @Override // X.InterfaceC1848730y6G
                    public final void LIZIZ(InterfaceC1821606y3 interfaceC1821606y3) throws JSONException {
                        if (interfaceC1821606y3 == null) {
                            return;
                        }
                        c1821506y2.LJIILJJIL(CollectionsKt__CollectionsJVMKt.listOf(interfaceC1821606y3));
                        c1821506y2.LJIILL();
                    }
                };
                LiveIMShareTitleWithConListConfig liveIMShareTitleWithConListConfig = new LiveIMShareTitleWithConListConfig(builder.LIZ);
                liveIMShareTitleWithConListConfig.LIZIZ = builder.LIZIZ;
                liveIMShareTitleWithConListConfig.LIZJ = builder.LIZJ;
                liveIMShareTitleWithConListConfig.LIZLLL = builder.LIZLLL;
                liveIMShareTitleWithConListConfig.LJ = builder.LJ;
                liveIMShareTitleWithConListConfig.LJFF = builder.LJFF;
                liveIMShareTitleWithConListConfig.LJI = builder.LJII;
                liveIMShareTitleWithConListConfig.LJII = interfaceC20691615rD;
                liveIMShareTitleWithConListConfig.LJIIIIZZ = interfaceC1848730y6G;
                liveIMShareTitleWithConListConfig.LJIIIZ = builder.LJIIIIZZ;
                iLiveShareService.addShareContactsListComponent(liveIMShareTitleWithConListConfig);
            }
            ILiveShareService iLiveShareService2 = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
            if (iLiveShareService2 != null) {
                final C1821506y2 c1821506y22 = (C1821506y2) aLambdaS118S0400000_42.l3;
                Activity activity2 = (Activity) aLambdaS118S0400000_42.l1;
                ViewGroup viewGroup2 = (ViewGroup) aLambdaS118S0400000_42.l2;
                final View view = c1821506y22.LJII;
                LiveIMSharePostscriptConfig.Builder builder2 = new LiveIMSharePostscriptConfig.Builder(activity2);
                builder2.LIZIZ = viewGroup2;
                WeakReference<InterfaceC1788906sm> weakReferenceLIZLLL2 = c1821506y22.LIZJ.LIZLLL();
                if (weakReferenceLIZLLL2 != null && (interfaceC1788906sm = weakReferenceLIZLLL2.get()) != null) {
                    lifecycleFragment = interfaceC1788906sm.getLifecycleFragment();
                } else {
                    lifecycleFragment = null;
                }
                builder2.setFragment(lifecycleFragment);
                InterfaceC1848750y6I interfaceC1848750y6I = new InterfaceC1848750y6I() { // from class: X.06y8
                    @Override // X.InterfaceC1848750y6I
                    public final void LIZ() {
                        InterfaceC1788906sm interfaceC1788906sm3;
                        ALogger.i("MoreMixSharePanel", "onOutSideClick");
                        WeakReference<InterfaceC1788906sm> weakReferenceLIZLLL3 = c1821506y22.LIZJ.LIZLLL();
                        if (weakReferenceLIZLLL3 != null && (interfaceC1788906sm3 = weakReferenceLIZLLL3.get()) != null) {
                            interfaceC1788906sm3.closeDialog();
                        }
                    }

                    @Override // X.InterfaceC1848750y6I
                    public final void LIZIZ(boolean z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("panelShow: ");
                        sb.append(z);
                        ALogger.i("MoreMixSharePanel", StringBuilderCache.release(sb));
                        if (z) {
                            View view2 = view;
                            if (view2 != null) {
                                view2.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        View view3 = view;
                        if (view3 == null) {
                            return;
                        }
                        view3.setVisibility(8);
                    }

                    @Override // X.InterfaceC1848750y6I
                    public final void LIZJ(List<? extends InterfaceC1821606y3> toIMContact) throws JSONException {
                        InterfaceC1788906sm interfaceC1788906sm3;
                        Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                        ALogger.i("MoreMixSharePanel", "onMsgSend");
                        c1821506y22.LJIILJJIL(toIMContact);
                        c1821506y22.LJIILL();
                        WeakReference<InterfaceC1788906sm> weakReferenceLIZLLL3 = c1821506y22.LIZJ.LIZLLL();
                        if (weakReferenceLIZLLL3 != null && (interfaceC1788906sm3 = weakReferenceLIZLLL3.get()) != null) {
                            interfaceC1788906sm3.closeDialog();
                        }
                    }

                    @Override // X.InterfaceC1848750y6I
                    public final void LIZLLL(boolean z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showKeyBoard: ");
                        sb.append(z);
                        ALogger.i("MoreMixSharePanel", StringBuilderCache.release(sb));
                        final C1821506y2 c1821506y23 = c1821506y22;
                        View view2 = c1821506y23.LJIIIIZZ;
                        if (view2 != null) {
                            if (z) {
                                final int height = view2.getHeight();
                                View view3 = c1821506y23.LJIIIZ;
                                if (view3 != null) {
                                    view3.setTranslationY(height);
                                }
                                View view4 = c1821506y23.LJIIIZ;
                                if (view4 != null) {
                                    TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.06y9
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            View view5 = c1821506y23.LJIIIZ;
                                            if (view5 != null) {
                                                view5.setTranslationY(0.0f);
                                            }
                                            View view6 = c1821506y23.LJIIIZ;
                                            if (view6 != null) {
                                                LayoutParamExtensionsKt.LJIIJ(view6, view6.getHeight() - height);
                                            }
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            View view5 = c1821506y23.LJIIIZ;
                            if (view5 != null) {
                                view5.setTranslationY(0.0f);
                            }
                            View view6 = c1821506y23.LJIIIZ;
                            if (view6 == null) {
                                return;
                            }
                            LayoutParamExtensionsKt.LJIIJ(view6, -2);
                        }
                    }
                };
                LiveIMSharePostscriptConfig liveIMSharePostscriptConfig = new LiveIMSharePostscriptConfig(builder2.LIZ);
                liveIMSharePostscriptConfig.LIZIZ = builder2.LIZIZ;
                liveIMSharePostscriptConfig.LIZJ = builder2.LIZJ;
                liveIMSharePostscriptConfig.LIZLLL = shareParams;
                liveIMSharePostscriptConfig.LJ = builder2.LIZLLL;
                liveIMSharePostscriptConfig.LJFF = builder2.LJ;
                liveIMSharePostscriptConfig.LJI = builder2.LJFF;
                liveIMSharePostscriptConfig.LJII = false;
                liveIMSharePostscriptConfig.LJIIIIZZ = true;
                liveIMSharePostscriptConfig.LJIIIZ = interfaceC1848750y6I;
                liveIMSharePostscriptConfig.LJIIJ = builder2.LJI;
                final InterfaceC1259104pW interfaceC1259104pWAddSharePostscriptComponent = iLiveShareService2.addSharePostscriptComponent(liveIMSharePostscriptConfig);
                if (interfaceC1259104pWAddSharePostscriptComponent != null) {
                    C1821506y2 c1821506y23 = (C1821506y2) aLambdaS118S0400000_42.l3;
                    View viewLIZIZ = c1821506y23.LIZJ.LIZIZ(R.id._1fo_res_0x7f0ab2a4);
                    if (viewLIZIZ != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZIZ, new ACListenerS40S0100000_2(interfaceC1259104pWAddSharePostscriptComponent, 647));
                    }
                    WeakReference<InterfaceC1788906sm> weakReferenceLIZLLL3 = c1821506y23.LIZJ.LIZLLL();
                    if (weakReferenceLIZLLL3 != null) {
                        obj2 = (InterfaceC1788906sm) weakReferenceLIZLLL3.get();
                    }
                    if ((obj2 instanceof Dialog) && (dialog = (Dialog) obj2) != null) {
                        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04pX
                            @Override // android.content.DialogInterface.OnKeyListener
                            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                                if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
                                    return ((C1259004pV) interfaceC1259104pWAddSharePostscriptComponent).LIZ.onBackPressed();
                                }
                                return false;
                            }
                        });
                    }
                    View view2 = c1821506y23.LJIIIIZZ;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(interfaceC1259104pWAddSharePostscriptComponent, 648));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS118S0400000_42(ShareAwemeIMMethod shareAwemeIMMethod, ShareAwemeIMMethod shareAwemeIMMethod2, C16LP c16lp, Aweme aweme, CompletionBlock<C16LR> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l3 = shareAwemeIMMethod;
        this.l2 = shareAwemeIMMethod2;
        this.l0 = c16lp;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0400000_42(IMPushBannerManager iMPushBannerManager, C15HU c15hu, C15HW c15hw, C15HV c15hv, int i) {
        super(1);
        this.$t = i;
        this.l3 = iMPushBannerManager;
        this.l1 = c15hu;
        this.l2 = c15hw;
        this.l0 = c15hv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS118S0400000_42(AheadLoadLynxManager aheadLoadLynxManager, AheadLoadLynxManager aheadLoadLynxManager2, DitoViewModel ditoViewModel, Map<String, DitoNode> map, Map<String, DitoNode> map2) {
        super(1);
        this.$t = map2;
        this.l3 = aheadLoadLynxManager;
        this.l1 = aheadLoadLynxManager2;
        this.l0 = ditoViewModel;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0400000_42(C1821506y2 c1821506y2, Activity activity, ViewGroup viewGroup, ViewGroup viewGroup2, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1821506y2;
        this.l1 = activity;
        this.l0 = viewGroup;
        this.l2 = viewGroup2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS118S0400000_42(DecorateQrChannel decorateQrChannel, DecorateQrChannel decorateQrChannel2, CreateGroupShareQrCodeDialog createGroupShareQrCodeDialog, Function1<? super DecorateQrChannel, Unit> function1, Function1<? super DecorateQrChannel, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l0 = decorateQrChannel;
        this.l3 = decorateQrChannel2;
        this.l2 = createGroupShareQrCodeDialog;
        this.l1 = function1;
    }
}
