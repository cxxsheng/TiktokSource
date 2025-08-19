package kotlin.jvm.internal;

import X.AbstractC2301711EwQ;
import X.AbstractC2325061Fsz;
import X.AnonymousClass0851;
import X.C01Y6;
import X.C037V;
import X.C0JX0;
import X.C1018870cVm;
import X.C1019010cW0;
import X.C1478905js;
import X.C14S8;
import X.C18F0;
import X.C1AAE;
import X.C1F2B;
import X.C1F2C;
import X.C1F6D;
import X.C1FDF;
import X.C1FL7;
import X.C1FPV;
import X.C1FT3;
import X.C1FYU;
import X.C1G4J;
import X.C1G4K;
import X.C2188011AdQ;
import X.C2188161Adf;
import X.C2305631F6o;
import X.C2305641F6p;
import X.C2305651F6q;
import X.C2309231FKk;
import X.C2324411Frw;
import X.C2324781FsX;
import X.C2324911Fsk;
import X.C2324921Fsl;
import X.C2324941Fsn;
import X.C2324971Fsq;
import X.C2325221FtF;
import X.C2325231FtG;
import X.C2325751Fu6;
import X.C2325841FuF;
import X.C550980LcT;
import X.C678480Qcd;
import X.C681840Qi3;
import X.C950870ak6;
import X.C964180b5Z;
import X.InterfaceC1101290eei;
import X.InterfaceC2310391FOw;
import X.InterfaceC2325401FtX;
import X.InterfaceC2326041FuZ;
import X.InterfaceC2326081Fud;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.os.IBinder;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.PipelineManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabLabelUiRes;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.FeedbackDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.MoreRecommendCardDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveFeedbackCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveMoreRecommendCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.data.ChatReceiveFeedbackStatus;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatCard;
import com.ss.android.ugc.aweme.dsp.anchor.FeedCreateMusicPlaylistFragment;
import com.ss.android.ugc.aweme.dsp.playlist.create.MusicPlaylistCreateResponse;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoEntranceFragment;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoLogParams;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.homepage.tab.business.ActivityHomeTab;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownScene;
import com.ss.android.ugc.aweme.shortvideo.countdown.CountdownState;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView;
import com.ss.android.ugc.aweme.specact.pendant.view.AlphaVideoPendant;
import com.ss.android.ugc.aweme.specact.pendant.view.LottiePendant;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadVideoHandler;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.BackgroundVideoStickerPresenter;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS272S0300000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS272S0300000_50(C14S8 c14s8, C14S8 c14s82, List<? extends AbstractC2301711EwQ> list, InterfaceC1101290eei interfaceC1101290eei) {
        super(1);
        this.$t = interfaceC1101290eei;
        this.l1 = c14s8;
        this.l0 = c14s82;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS272S0300000_50(C2305641F6p c2305641F6p, C2305641F6p c2305641F6p2, SLAnnieXMonitor sLAnnieXMonitor, Function1<? super Map<String, Object>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c2305641F6p;
        this.l2 = c2305641F6p2;
        this.l0 = sLAnnieXMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(C1FDF c1fdf, UploadPicData uploadPicData, DiyPropUploadVideoHandler diyPropUploadVideoHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1fdf;
        this.l1 = uploadPicData;
        this.l2 = diyPropUploadVideoHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(C1FDF c1fdf, UploadPicData uploadPicData, BackgroundVideoStickerPresenter backgroundVideoStickerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1fdf;
        this.l1 = uploadPicData;
        this.l2 = backgroundVideoStickerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(C1FL7 c1fl7, ActivityTabLabelUiRes activityTabLabelUiRes, ActivityHomeTab activityHomeTab, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1fl7;
        this.l1 = activityTabLabelUiRes;
        this.l2 = activityHomeTab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(C1FYU c1fyu, AnonymousClass0851 anonymousClass0851, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1fyu;
        this.l0 = anonymousClass0851;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS272S0300000_50(C2325221FtF c2325221FtF, C2325221FtF c2325221FtF2, Ref.ObjectRef<C1AAE> objectRef, C037V c037v) {
        super(1);
        this.$t = c037v;
        this.l1 = c2325221FtF;
        this.l0 = c2325221FtF2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(PipelineManager pipelineManager, Pipeline pipeline, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = pipelineManager;
        this.l1 = pipeline;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(CountdownScene countdownScene, View view, CountdownScene.AnonymousClass7 anonymousClass7, int i) {
        super(1);
        this.$t = i;
        this.l1 = countdownScene;
        this.l0 = view;
        this.l2 = anonymousClass7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(LottiePendant lottiePendant, InterfaceC2310391FOw interfaceC2310391FOw, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l2 = lottiePendant;
        this.l1 = interfaceC2310391FOw;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(LottiePendant lottiePendant, C1FPV c1fpv, RelativeLayout relativeLayout, int i) {
        super(1);
        this.$t = i;
        this.l2 = lottiePendant;
        this.l1 = c1fpv;
        this.l0 = relativeLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(Ref.IntRef intRef, MoreRecommendCardDelegate moreRecommendCardDelegate, C2324411Frw c2324411Frw, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l2 = moreRecommendCardDelegate;
        this.l0 = c2324411Frw;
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
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ((AlphaVideoPendant) aLambdaS272S0300000_50.l2).LJIILJJIL((C1FPV) aLambdaS272S0300000_50.l1, (RelativeLayout) aLambdaS272S0300000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ((AlphaVideoPendant) aLambdaS272S0300000_50.l2).LJIILJJIL((C1FPV) aLambdaS272S0300000_50.l1, (RelativeLayout) aLambdaS272S0300000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ((LottiePendant) aLambdaS272S0300000_50.l2).LJIILJJIL((C1FPV) aLambdaS272S0300000_50.l1, (RelativeLayout) aLambdaS272S0300000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ((LottiePendant) aLambdaS272S0300000_50.l2).LJIILJJIL((C1FPV) aLambdaS272S0300000_50.l1, (RelativeLayout) aLambdaS272S0300000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(47));
        PipelineManager pipelineManager = (PipelineManager) aLambdaS272S0300000_50.l2;
        Pipeline pipeline = (Pipeline) aLambdaS272S0300000_50.l1;
        IBinder windowToken = ((View) aLambdaS272S0300000_50.l0).getWindowToken();
        Intrinsics.checkExpressionValueIsNotNull(windowToken, "decorView.windowToken");
        pipelineManager.LJIIJ(pipeline, windowToken, (View) aLambdaS272S0300000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(49));
        PipelineManager pipelineManager = (PipelineManager) aLambdaS272S0300000_50.l2;
        Activity activity = (Activity) aLambdaS272S0300000_50.l0;
        IBinder windowToken = ((View) aLambdaS272S0300000_50.l1).getWindowToken();
        Intrinsics.checkExpressionValueIsNotNull(windowToken, "view.windowToken");
        View rootView = ((View) aLambdaS272S0300000_50.l1).getRootView();
        Intrinsics.checkExpressionValueIsNotNull(rootView, "view.rootView");
        pipelineManager.LIZLLL(activity, windowToken, rootView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        final LottiePendant lottiePendant = (LottiePendant) aLambdaS272S0300000_50.l2;
        final LottieAnimationView lottieAnimationView = lottiePendant.B;
        InterfaceC2310391FOw interfaceC2310391FOw = (InterfaceC2310391FOw) aLambdaS272S0300000_50.l1;
        final Runnable runnable = (Runnable) aLambdaS272S0300000_50.l0;
        lottieAnimationView.setRepeatCount(0);
        lottieAnimationView.setRepeatMode(1);
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.1FP6
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                lottieAnimationView.removeAnimatorListener(this);
                runnable.run();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                lottiePendant.n.h.setValue(Integer.valueOf(lottieAnimationView.getRepeatCount()));
            }
        });
        lottieAnimationView.playAnimation();
        lottiePendant.LJIIZILJ(interfaceC2310391FOw);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        C01Y6 it = (C01Y6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1FDF c1fdf = (C1FDF) aLambdaS272S0300000_50.l0;
        if (c1fdf != null) {
            c1fdf.onSuccess();
        }
        String imgPath = ((UploadPicData) aLambdaS272S0300000_50.l1).getImgPath();
        if (imgPath != null) {
            BackgroundVideoStickerPresenter backgroundVideoStickerPresenter = (BackgroundVideoStickerPresenter) aLambdaS272S0300000_50.l2;
            backgroundVideoStickerPresenter.f.get().LIZJ(imgPath, new ALambdaS224S1100000_50(backgroundVideoStickerPresenter, imgPath, 10));
            backgroundVideoStickerPresenter.y = 0;
            backgroundVideoStickerPresenter.LJIIIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        String title;
        int iIntValue = ((Number) obj).intValue();
        String str = "";
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        ((C1FL7) aLambdaS272S0300000_50.l0).getClass();
                    }
                } else {
                    ((C1FL7) aLambdaS272S0300000_50.l0).getClass();
                    return Unit.INSTANCE;
                }
            } else {
                ((ActivityTabLabelUiRes) aLambdaS272S0300000_50.l1).setLabelText("");
                ((C1FL7) aLambdaS272S0300000_50.l0).getClass();
            }
        } else {
            ((C1FL7) aLambdaS272S0300000_50.l0).getClass();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (title = topTabAbility.getTitle(((ActivityHomeTab) aLambdaS272S0300000_50.l2).tabId())) == null) {
            title = "";
        }
        ActivityHomeTab activityHomeTab = (ActivityHomeTab) aLambdaS272S0300000_50.l2;
        String strLJIIIIZZ = activityHomeTab.l;
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = activityHomeTab.j.LJIIIIZZ(activityHomeTab.tabId());
        }
        String labelText = ((ActivityTabLabelUiRes) aLambdaS272S0300000_50.l1).getLabelText();
        if (labelText != null) {
            if (Intrinsics.areEqual(labelText, "")) {
                str = "dot";
            } else {
                str = labelText;
            }
        }
        C2309231FKk.LIZ(title, strLJIIIIZZ, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        String title;
        int iIntValue = ((Number) obj).intValue();
        String str = "";
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        ((C1FL7) aLambdaS272S0300000_50.l0).getClass();
                    }
                } else {
                    ((C1FL7) aLambdaS272S0300000_50.l0).getClass();
                    return Unit.INSTANCE;
                }
            } else {
                ((ActivityTabLabelUiRes) aLambdaS272S0300000_50.l1).setLabelText("");
                ((C1FL7) aLambdaS272S0300000_50.l0).getClass();
            }
        } else {
            ((C1FL7) aLambdaS272S0300000_50.l0).getClass();
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (title = topTabAbility.getTitle(((ActivityHomeTab) aLambdaS272S0300000_50.l2).tabId())) == null) {
            title = "";
        }
        ActivityHomeTab activityHomeTab = (ActivityHomeTab) aLambdaS272S0300000_50.l2;
        String strLJIIIIZZ = activityHomeTab.l;
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = activityHomeTab.j.LJIIIIZZ(activityHomeTab.tabId());
        }
        String labelText = ((ActivityTabLabelUiRes) aLambdaS272S0300000_50.l1).getLabelText();
        if (labelText != null) {
            if (Intrinsics.areEqual(labelText, "")) {
                str = "dot";
            } else {
                str = labelText;
            }
        }
        C2309231FKk.LIZ(title, strLJIIIIZZ, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ValueAnimator it = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C1FYU) aLambdaS272S0300000_50.l1).LJ() - ((AnonymousClass0851) aLambdaS272S0300000_50.l0).LIZIZ <= ((View) aLambdaS272S0300000_50.l2).getMeasuredHeight()) {
            ((C1FYU) aLambdaS272S0300000_50.l1).LIZLLL(Math.min(0.0f, (r1 - ((View) aLambdaS272S0300000_50.l2).getMeasuredHeight()) + ((View) aLambdaS272S0300000_50.l2).getTranslationY()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ValueAnimator it = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iLJ = ((C1FYU) aLambdaS272S0300000_50.l1).LJ() - ((AnonymousClass0851) aLambdaS272S0300000_50.l0).LIZIZ;
        if (iLJ <= ((View) aLambdaS272S0300000_50.l2).getMeasuredHeight()) {
            float measuredHeight = ((View) aLambdaS272S0300000_50.l2).getMeasuredHeight() - ((View) aLambdaS272S0300000_50.l2).getTranslationY();
            float f = iLJ;
            if (measuredHeight > f) {
                ((C1FYU) aLambdaS272S0300000_50.l1).LIZLLL(Math.min((-measuredHeight) + f, 0.0f));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        C1FT3 c1ft3;
        CountdownState state = (CountdownState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        CountdownScene countdownScene = (CountdownScene) aLambdaS272S0300000_50.l1;
        VolumeTapsView volumeTapsView = countdownScene.volumeTapsView;
        if (volumeTapsView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeTapsView");
            volumeTapsView = null;
        }
        countdownScene.translateViews(volumeTapsView.getStopPosition(), state.getStartTime(), state.getMaxDuration());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((View) aLambdaS272S0300000_50.l0).getViewTreeObserver(), (CountdownScene.AnonymousClass7) aLambdaS272S0300000_50.l2);
        if (!((CountdownScene) aLambdaS272S0300000_50.l1).getEnableCountdownOpt() && (c1ft3 = ((CountdownScene) aLambdaS272S0300000_50.l1).onClickRecordListener) != null) {
            c1ft3.LIZ((int) (state.getStartTime() + state.getSdkRecordTime()), (int) (state.getStartTime() + state.getMaxDuration()), state.getMusicPath());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        C01Y6 it = (C01Y6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1FDF c1fdf = (C1FDF) aLambdaS272S0300000_50.l0;
        if (c1fdf != null) {
            c1fdf.onSuccess();
        }
        String imgPath = ((UploadPicData) aLambdaS272S0300000_50.l1).getImgPath();
        if (imgPath != null) {
            DiyPropUploadVideoHandler diyPropUploadVideoHandler = (DiyPropUploadVideoHandler) aLambdaS272S0300000_50.l2;
            diyPropUploadVideoHandler.getClass();
            AVServiceImpl.LIZ().getVideoLegalCheckerAndToastService(diyPropUploadVideoHandler.b).isVideoLengthOrTypeSupportedAndShowErrToast(imgPath, true, 3600000, new ALambdaS224S1100000_50(diyPropUploadVideoHandler, imgPath, 9));
            diyPropUploadVideoHandler.A = 0;
            diyPropUploadVideoHandler.LJIIJ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", C1G4K.LIZIZ((TagInteractionStickerStruct) aLambdaS272S0300000_50.l2));
        creativeMobEvent.appendParam("tag_id", C1G4J.LIZIZ((TagInteractionStickerStruct) aLambdaS272S0300000_50.l2));
        C1G4K.LIZ((CreationData) aLambdaS272S0300000_50.l0, creativeMobEvent);
        Integer num = (Integer) aLambdaS272S0300000_50.l1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        TagInteractionStickerStruct tagInteractionStickerStruct = (TagInteractionStickerStruct) aLambdaS272S0300000_50.l2;
        ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct = tagInteractionStickerStruct.shootPositionTag;
        if (shootPositionTagInteractionStickerStruct != null) {
            creativeMobEvent.appendParam("shoot_position_id", shootPositionTagInteractionStickerStruct.shootPositionId);
            creativeMobEvent.appendParam("shoot_position_name", tagInteractionStickerStruct.title);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        C18F0 c18f0LIZ;
        InterfaceC2326081Fud interfaceC2326081Fud = (InterfaceC2326081Fud) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get saveData: ");
        sb.append(interfaceC2326081Fud);
        C2324781FsX.LIZ("updateFeedbackStatus", StringBuilderCache.release(sb));
        if (interfaceC2326081Fud instanceof HistoryReceiveFeedbackCardDataItem) {
            HistoryReceiveFeedbackCardDataItem historyReceiveFeedbackCardDataItem = (HistoryReceiveFeedbackCardDataItem) interfaceC2326081Fud;
            C18F0 card = historyReceiveFeedbackCardDataItem.getCard();
            if (card != null) {
                c18f0LIZ = C18F0.LIZ(card, ((ChatReceiveFeedbackStatus) aLambdaS272S0300000_50.l0).getValue());
            } else {
                c18f0LIZ = null;
            }
            HistoryReceiveFeedbackCardDataItem historyReceiveFeedbackCardDataItemCopy = historyReceiveFeedbackCardDataItem.copy(c18f0LIZ, historyReceiveFeedbackCardDataItem.id);
            ((FeedbackDelegate) aLambdaS272S0300000_50.l2).c.LIZIZ(historyReceiveFeedbackCardDataItemCopy, ((C2324971Fsq) aLambdaS272S0300000_50.l1).LJI);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update history: ");
            sb2.append(historyReceiveFeedbackCardDataItemCopy);
            sb2.append(" success");
            C2324781FsX.LIZ("updateFeedbackStatus", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        C2324941Fsn saveHistoryData = (C2324941Fsn) obj;
        Intrinsics.checkNotNullParameter(saveHistoryData, "$this$saveHistoryData");
        C14S8 c14s8 = (C14S8) aLambdaS272S0300000_50.l1;
        List list = (List) aLambdaS272S0300000_50.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((AbstractC2325061Fsz) it.next()).LIZ()));
        }
        return new HistoryReceiveMoreRecommendCardDataItem(c14s8, arrayList, ((C2324411Frw) ((InterfaceC1101290eei) aLambdaS272S0300000_50.l2)).LJIIJ, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        boolean z;
        String str = (String) obj;
        C2324911Fsk c2324911Fsk = null;
        ((C2325841FuF) aLambdaS272S0300000_50.l2).LJFF = null;
        if (str != null && str.length() != 0) {
            TextRender textRender = ((C2325841FuF) aLambdaS272S0300000_50.l2).LIZIZ;
            C2325751Fu6 c2325751Fu6 = (C2325751Fu6) aLambdaS272S0300000_50.l1;
            C2324921Fsl c2324921Fsl = c2325751Fu6.LJFF;
            if (c2324921Fsl != null) {
                c2324911Fsk = c2324921Fsl.LIZ;
            }
            int i = c2325751Fu6.LJIIJ;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            SpannableStringBuilder spannableStringBuilderLIZJ = TextRender.LIZJ(textRender, str, c2324911Fsk, z, i, 48);
            C2325751Fu6 c2325751Fu62 = (C2325751Fu6) aLambdaS272S0300000_50.l1;
            c2325751Fu62.getClass();
            Intrinsics.checkNotNullParameter(spannableStringBuilderLIZJ, "<set-?>");
            c2325751Fu62.LJI = spannableStringBuilderLIZJ;
            InterfaceC2325401FtX interfaceC2325401FtX = ((C2325841FuF) aLambdaS272S0300000_50.l2).LIZJ;
            C2325751Fu6 c2325751Fu63 = (C2325751Fu6) aLambdaS272S0300000_50.l1;
            interfaceC2325401FtX.LIZIZ(c2325751Fu63, c2325751Fu63);
            InterfaceC2326041FuZ interfaceC2326041FuZ = (InterfaceC2326041FuZ) aLambdaS272S0300000_50.l0;
            interfaceC2326041FuZ.LJIILJJIL(((C2325751Fu6) aLambdaS272S0300000_50.l1).LJII, new ALambdaS174S1100000_50(interfaceC2326041FuZ, str, 16));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        Pipeline pipeline = (Pipeline) obj;
        ExtKt.LIZJ("BSTModelManager", new ALambdaS878S0100000_47(aLambdaS272S0300000_50, 1));
        Set<C1F2C> set = ((BSTNodeCreatorManager) aLambdaS272S0300000_50.l2).LIZ.get((Activity) aLambdaS272S0300000_50.l0);
        if (set != null) {
            set.remove((C1F2C) aLambdaS272S0300000_50.l1);
        }
        BSTNodeCreatorManager bSTNodeCreatorManager = (BSTNodeCreatorManager) aLambdaS272S0300000_50.l2;
        C1F2C c1f2c = (C1F2C) aLambdaS272S0300000_50.l1;
        bSTNodeCreatorManager.getClass();
        if (SettingsManager.LIZJ.LJIIJ()) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String str = c1f2c.LJFF;
            PageFinder pageFinderVia = PageFinder.via(c1f2c.LJI);
            Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(creator.bindView)");
            Object obj2 = btmSDK.createReportParams(str, pageFinderVia).get("btm");
            if (obj2 != null && (obj2 instanceof String)) {
                String str2 = (String) obj2;
                boolean zLJFF = SettingsManager.LJFF(str2);
                if (SettingsManager.LJIIIIZZ(str2)) {
                    C1F2B c1f2b = c1f2c.LJIIIIZZ;
                    IBstReporter iBstReporter = c1f2b.LJFF;
                    String str3 = c1f2b.LJI;
                    if (iBstReporter != null && str3 != null && str3.length() != 0) {
                        iBstReporter.report(str3, new LinkedHashMap());
                    }
                }
                if (zLJFF) {
                    BSTNodeCreatorManager.LJ(c1f2c, pipeline);
                }
            } else {
                BSTNodeCreatorManager.LJ(c1f2c, pipeline);
            }
        } else {
            BSTNodeCreatorManager.LJ(c1f2c, pipeline);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        ((Boolean) obj).booleanValue();
        C2305651F6q c2305651F6q = new C2305651F6q();
        C2305631F6o c2305631F6o = new C2305631F6o();
        String str = ((C2305641F6p) aLambdaS272S0300000_50.l1).LIZ;
        c2305651F6q.LIZIZ = str;
        JSONObject jSONObjectLJ = C1F6D.LJ(str);
        String strLJIIJ = C1F6D.LJIIJ(jSONObjectLJ, "root_cause");
        if (strLJIIJ.length() > 0) {
            c2305631F6o.LIZLLL = strLJIIJ;
        }
        JSONObject jSONObjectLJI = C1F6D.LJI("context", jSONObjectLJ, C1F6D.LIZLLL());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayListLJIIIIZZ = C1F6D.LJIIIIZZ(jSONObjectLJI);
        int i = 0;
        while (true) {
            Intrinsics.checkNotNullParameter(arrayListLJIIIIZZ, "<this>");
            if (i >= arrayListLJIIIIZZ.size()) {
                break;
            }
            Object obj2 = arrayListLJIIIIZZ.get(i);
            Intrinsics.checkNotNullExpressionValue(obj2, "contextKeys[i]");
            String str2 = (String) obj2;
            JSONObject obj3 = C1F6D.LJI(str2, jSONObjectLJI, C1F6D.LIZLLL());
            C950870ak6.LIZ.getClass();
            Intrinsics.checkNotNullParameter(obj3, "obj");
            linkedHashMap.put(str2, String.valueOf(obj3));
            i++;
        }
        c2305631F6o.LJ = linkedHashMap;
        int i2 = ((C2305641F6p) aLambdaS272S0300000_50.l1).LIZIZ;
        c2305651F6q.LIZ = 201;
        if (i2 == 1101) {
            c2305651F6q.LIZ = 1101;
        }
        c2305631F6o.LIZ = c2305651F6q;
        c2305631F6o.LIZJ = System.currentTimeMillis();
        ((SLAnnieXMonitor) aLambdaS272S0300000_50.l2).LJIIL(c2305631F6o, (Function1) aLambdaS272S0300000_50.l0);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        Long l;
        InterfaceC2326081Fud interfaceC2326081Fud = (InterfaceC2326081Fud) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get saveData: ");
        sb.append(interfaceC2326081Fud);
        C2324781FsX.LIZ("onClickMoreCard", StringBuilderCache.release(sb));
        if (interfaceC2326081Fud instanceof HistoryReceiveMoreRecommendCardDataItem) {
            HistoryReceiveMoreRecommendCardDataItem historyReceiveMoreRecommendCardDataItem = (HistoryReceiveMoreRecommendCardDataItem) interfaceC2326081Fud;
            List<Long> cardIdList = historyReceiveMoreRecommendCardDataItem.getCardIdList();
            C14S8 card = historyReceiveMoreRecommendCardDataItem.getCard();
            List<HistoryChatCard> listLIZ = null;
            if (card != null) {
                listLIZ = card.LIZ();
            }
            int i = ((Ref.IntRef) aLambdaS272S0300000_50.l1).element;
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    if (listLIZ == null) {
                        break;
                    }
                    HistoryChatCard historyChatCard = (HistoryChatCard) CollectionsKt___CollectionsKt.getOrNull(listLIZ, i2);
                    if (historyChatCard == null || cardIdList == null || (l = (Long) CollectionsKt___CollectionsKt.getOrNull(cardIdList, i2)) == null) {
                        break;
                    }
                    long jLongValue = l.longValue();
                    ((MoreRecommendCardDelegate) aLambdaS272S0300000_50.l2).LIZJ.LIZJ(new HistoryReceiveCardDataItem(historyChatCard, jLongValue), ((C2324411Frw) aLambdaS272S0300000_50.l0).LJII);
                    if (TypeIntrinsics.isMutableList(cardIdList)) {
                        cardIdList.remove(Long.valueOf(jLongValue));
                    }
                    if (TypeIntrinsics.isMutableList(listLIZ)) {
                        listLIZ.remove(historyChatCard);
                    }
                    i2++;
                } else if (listLIZ != null) {
                    break;
                }
            }
            if (!listLIZ.isEmpty() && cardIdList != null && !cardIdList.isEmpty()) {
                ((MoreRecommendCardDelegate) aLambdaS272S0300000_50.l2).LIZJ.LIZJ(interfaceC2326081Fud, ((C2324411Frw) aLambdaS272S0300000_50.l0).LJII);
            } else {
                ((MoreRecommendCardDelegate) aLambdaS272S0300000_50.l2).LIZJ.LIZ(historyReceiveMoreRecommendCardDataItem.getId());
            }
            C2324781FsX.LIZ("onClickMoreCard", "update message success");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        String strLIZIZ;
        String strLIZJ;
        String strLIZLLL;
        String strLIZ;
        String strLJIIIIZZ;
        String strLJIIIZ;
        String strLJFF;
        List<C1018870cVm> listLIZ;
        String strLJI;
        C964180b5Z c964180b5ZLJIIJ;
        C2325231FtG setState = (C2325231FtG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C2325221FtF c2325221FtF = (C2325221FtF) aLambdaS272S0300000_50.l1;
        C1018870cVm c1018870cVmLJ = null;
        if (c2325221FtF != null) {
            strLIZIZ = c2325221FtF.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C2325221FtF c2325221FtF2 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF2 != null) {
            strLIZJ = c2325221FtF2.LIZJ();
        } else {
            strLIZJ = null;
        }
        C2325221FtF c2325221FtF3 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF3 != null) {
            strLIZLLL = c2325221FtF3.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        C2325221FtF c2325221FtF4 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF4 != null) {
            strLIZ = c2325221FtF4.LIZ();
        } else {
            strLIZ = null;
        }
        C1019010cW0 c1019010cW0 = new C1019010cW0(strLIZJ, strLIZLLL, strLIZ);
        C2325221FtF c2325221FtF5 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF5 != null) {
            strLJIIIIZZ = c2325221FtF5.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        C2325221FtF c2325221FtF6 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF6 != null) {
            strLJIIIZ = c2325221FtF6.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        C1478905js c1478905js = new C1478905js(strLJIIIIZZ, strLJIIIZ);
        C1AAE c1aae = (C1AAE) ((Ref.ObjectRef) aLambdaS272S0300000_50.l0).element;
        C2325221FtF c2325221FtF7 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF7 != null) {
            strLJFF = c2325221FtF7.LJFF();
        } else {
            strLJFF = null;
        }
        C678480Qcd c678480Qcd = new C678480Qcd(strLJFF);
        C2325221FtF c2325221FtF8 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF8 != null && (c964180b5ZLJIIJ = c2325221FtF8.LJIIJ()) != null) {
            listLIZ = c964180b5ZLJIIJ.LIZ();
        } else {
            listLIZ = null;
        }
        C550980LcT c550980LcT = new C550980LcT(listLIZ);
        C2325221FtF c2325221FtF9 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF9 != null) {
            strLJI = c2325221FtF9.LJI();
        } else {
            strLJI = null;
        }
        C2325221FtF c2325221FtF10 = (C2325221FtF) aLambdaS272S0300000_50.l1;
        if (c2325221FtF10 != null) {
            c1018870cVmLJ = c2325221FtF10.LJ();
        }
        return C2325231FtG.LIZ(setState, strLIZIZ, c1019010cW0, c1478905js, null, c1aae, null, c678480Qcd, c550980LcT, strLJI, c1018870cVmLJ, (C037V) aLambdaS272S0300000_50.l2, 40);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        String str;
        String str2;
        String string;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer num;
        String str7;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.publishService().checkIsAlreadyPublishedWithoutToast();
        final String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        IExternalService.Companion companion = IExternalService.Companion;
        final C0JX0 c0jx0AlbumService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).albumService();
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            final PlaylistVideoEntranceFragment playlistVideoEntranceFragment = (PlaylistVideoEntranceFragment) aLambdaS272S0300000_50.l2;
            final C2188161Adf c2188161Adf = (C2188161Adf) aLambdaS272S0300000_50.l1;
            Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoEntranceFragment$observeLiveData$4$1$creation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                    Creation creation3 = creation2;
                    Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                    creation3.setAlbum(CreationDslKt.album(new ALambdaS268S0300000_46(playlistVideoEntranceFragment, c2188161Adf, c0jx0AlbumService, 12)));
                    creation3.setBizData(CreationDslKt.bizData(new ALambdaS170S1100000_46(string2, playlistVideoEntranceFragment, 9)));
                    creation3.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS922S0100000_38(c0jx0AlbumService, 272)));
                    creation3.setCallback(CreationDslKt.callback(AFLambdaS413S0000000_53.get$arr$(278)));
                    return Unit.INSTANCE;
                }
            });
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService();
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS272S0300000_50.l0;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(fragmentActivity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
        } else {
            C681840Qi3 c681840Qi3 = new C681840Qi3(0);
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment2 = (PlaylistVideoEntranceFragment) aLambdaS272S0300000_50.l2;
            C2188161Adf c2188161Adf2 = (C2188161Adf) aLambdaS272S0300000_50.l1;
            c681840Qi3.LJIIIIZZ = playlistVideoEntranceFragment2.uV(c2188161Adf2.LIZ, c2188161Adf2.LIZIZ);
            c681840Qi3.LJJIIJ(AlbumSelectState.DEFAULT);
            c681840Qi3.LIZIZ = string2;
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment3 = (PlaylistVideoEntranceFragment) aLambdaS272S0300000_50.l2;
            PlaylistVideoLogParams playlistVideoLogParams = playlistVideoEntranceFragment3.f;
            if (playlistVideoLogParams != null) {
                str = playlistVideoLogParams.a;
            } else {
                str = null;
            }
            c681840Qi3.LJ = str;
            c681840Qi3.LIZJ = "playlist_content_upload_entrance";
            PageContext pageContext = playlistVideoEntranceFragment3.e;
            String str8 = "feed_anchor_playlist_video_create_page";
            if (pageContext == null || (str2 = pageContext.a) == null) {
                str2 = "feed_anchor_playlist_video_create_page";
            }
            c681840Qi3.LIZLLL = str2;
            if (pageContext != null && (str7 = pageContext.a) != null) {
                str8 = str7;
            }
            c681840Qi3.LJFF = str8;
            c681840Qi3.LJIILJJIL(c0jx0AlbumService.getAlbumImportConfig().getImageRatio(), null);
            c681840Qi3.LJII(c0jx0AlbumService.getAlbumImportConfig().getVideoMinDuration(), c0jx0AlbumService.getAlbumImportConfig().getVideoMaxDuration());
            HashMap mapLIZJ = C2188011AdQ.LIZJ();
            PlaylistVideoEntranceFragment playlistVideoEntranceFragment4 = (PlaylistVideoEntranceFragment) aLambdaS272S0300000_50.l2;
            C2188161Adf c2188161Adf3 = (C2188161Adf) aLambdaS272S0300000_50.l1;
            PlaylistVideoLogParams playlistVideoLogParams2 = playlistVideoEntranceFragment4.f;
            if (playlistVideoLogParams2 == null || (num = playlistVideoLogParams2.f) == null || (string = num.toString()) == null) {
                string = ProfileManager.VERSION;
            }
            mapLIZJ.put("is_from_shoot_guide", string);
            PlaylistVideoLogParams playlistVideoLogParams3 = playlistVideoEntranceFragment4.f;
            String str9 = "";
            if (playlistVideoLogParams3 == null || (str3 = playlistVideoLogParams3.a) == null) {
                str3 = "";
            }
            mapLIZJ.put("from_item_id", str3);
            PlaylistVideoLogParams playlistVideoLogParams4 = playlistVideoEntranceFragment4.f;
            if (playlistVideoLogParams4 == null || (str4 = playlistVideoLogParams4.b) == null) {
                str4 = "";
            }
            mapLIZJ.put("from_playlist_id", str4);
            PlaylistVideoLogParams playlistVideoLogParams5 = playlistVideoEntranceFragment4.f;
            if (playlistVideoLogParams5 == null || (str5 = playlistVideoLogParams5.c) == null) {
                str5 = "";
            }
            mapLIZJ.put("from_author_id", str5);
            mapLIZJ.put("playlist_id", c2188161Adf3.LIZ);
            PlaylistVideoLogParams playlistVideoLogParams6 = playlistVideoEntranceFragment4.f;
            if (playlistVideoLogParams6 != null && (str6 = playlistVideoLogParams6.d) != null) {
                str9 = str6;
            }
            mapLIZJ.put("shoot_previous_page", str9);
            c681840Qi3.LJIIJ = new ShootPlaylistAnchorConfig(mapLIZJ);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_av_album_default_single", true);
            c0jx0AlbumService.startChooseMediaActivity((FragmentActivity) aLambdaS272S0300000_50.l0, bundleLIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS272S0300000_50 aLambdaS272S0300000_50, Object obj) {
        String title;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.publishService().checkIsAlreadyPublishedWithoutToast();
        IExternalService.Companion companion = IExternalService.Companion;
        C0JX0 c0jx0AlbumService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).albumService();
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS275S0300000_53((FeedCreateMusicPlaylistFragment) aLambdaS272S0300000_50.l2, (MusicPlaylistCreateResponse) aLambdaS272S0300000_50.l1, c0jx0AlbumService, 0));
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService();
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS272S0300000_50.l0;
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(fragmentActivity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
        } else {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C681840Qi3 c681840Qi3 = new C681840Qi3(0);
            FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment = (FeedCreateMusicPlaylistFragment) aLambdaS272S0300000_50.l2;
            String playListId = ((MusicPlaylistCreateResponse) aLambdaS272S0300000_50.l1).getPlayListId();
            SongListInfo songListInfo = ((MusicPlaylistCreateResponse) aLambdaS272S0300000_50.l1).getSongListInfo();
            if (songListInfo != null) {
                title = songListInfo.getTitle();
            } else {
                title = null;
            }
            c681840Qi3.LJIIIIZZ = feedCreateMusicPlaylistFragment.GV(playListId, title);
            c681840Qi3.LJJIIJ(AlbumSelectState.DEFAULT);
            c681840Qi3.LIZIZ = string;
            FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment2 = (FeedCreateMusicPlaylistFragment) aLambdaS272S0300000_50.l2;
            FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = feedCreateMusicPlaylistFragment2.I;
            if (feedAnchorPlaylistVideoCreatePageReportData != null) {
                str = feedAnchorPlaylistVideoCreatePageReportData.a;
            } else {
                str = null;
            }
            c681840Qi3.LJ = str;
            c681840Qi3.LIZJ = "playlist_content_upload_entrance";
            PageContext pageContext = feedCreateMusicPlaylistFragment2.e;
            String str7 = "feed_anchor_playlist_video_create_page";
            if (pageContext == null || (str2 = pageContext.a) == null) {
                str2 = "feed_anchor_playlist_video_create_page";
            }
            c681840Qi3.LIZLLL = str2;
            if (pageContext != null && (str6 = pageContext.a) != null) {
                str7 = str6;
            }
            c681840Qi3.LJFF = str7;
            c681840Qi3.LJIILJJIL(c0jx0AlbumService.getAlbumImportConfig().getImageRatio(), null);
            c681840Qi3.LJII(c0jx0AlbumService.getAlbumImportConfig().getVideoMinDuration(), c0jx0AlbumService.getAlbumImportConfig().getVideoMaxDuration());
            HashMap mapLIZJ = C2188011AdQ.LIZJ();
            FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment3 = (FeedCreateMusicPlaylistFragment) aLambdaS272S0300000_50.l2;
            MusicPlaylistCreateResponse musicPlaylistCreateResponse = (MusicPlaylistCreateResponse) aLambdaS272S0300000_50.l1;
            mapLIZJ.put("is_from_shoot_guide", String.valueOf(feedCreateMusicPlaylistFragment3.H));
            FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData2 = feedCreateMusicPlaylistFragment3.I;
            String str8 = "";
            if (feedAnchorPlaylistVideoCreatePageReportData2 == null || (str3 = feedAnchorPlaylistVideoCreatePageReportData2.a) == null) {
                str3 = "";
            }
            mapLIZJ.put("from_item_id", str3);
            FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData3 = feedCreateMusicPlaylistFragment3.I;
            if (feedAnchorPlaylistVideoCreatePageReportData3 == null || (str4 = feedAnchorPlaylistVideoCreatePageReportData3.b) == null) {
                str4 = "";
            }
            mapLIZJ.put("from_playlist_id", str4);
            FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData4 = feedCreateMusicPlaylistFragment3.I;
            if (feedAnchorPlaylistVideoCreatePageReportData4 == null || (str5 = feedAnchorPlaylistVideoCreatePageReportData4.c) == null) {
                str5 = "";
            }
            mapLIZJ.put("from_author_id", str5);
            String playListId2 = musicPlaylistCreateResponse.getPlayListId();
            if (playListId2 != null) {
                str8 = playListId2;
            }
            mapLIZJ.put("playlist_id", str8);
            mapLIZJ.put("shoot_previous_page", "playlist_anchor_detail");
            c681840Qi3.LJIIJ = new ShootPlaylistAnchorConfig(mapLIZJ);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_av_album_default_single", true);
            c0jx0AlbumService.startChooseMediaActivity((FragmentActivity) aLambdaS272S0300000_50.l0, bundleLIZLLL);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(PipelineManager pipelineManager, Activity activity, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = pipelineManager;
        this.l0 = activity;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(TagInteractionStickerStruct tagInteractionStickerStruct, CreationData creationData, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l2 = tagInteractionStickerStruct;
        this.l0 = creationData;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(ChatReceiveFeedbackStatus chatReceiveFeedbackStatus, FeedbackDelegate feedbackDelegate, C2324971Fsq c2324971Fsq, int i) {
        super(1);
        this.$t = i;
        this.l0 = chatReceiveFeedbackStatus;
        this.l2 = feedbackDelegate;
        this.l1 = c2324971Fsq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(FragmentActivity fragmentActivity, FeedCreateMusicPlaylistFragment feedCreateMusicPlaylistFragment, MusicPlaylistCreateResponse musicPlaylistCreateResponse, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l2 = feedCreateMusicPlaylistFragment;
        this.l1 = musicPlaylistCreateResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(FragmentActivity fragmentActivity, PlaylistVideoEntranceFragment playlistVideoEntranceFragment, C2188161Adf c2188161Adf, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l2 = playlistVideoEntranceFragment;
        this.l1 = c2188161Adf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(BSTNodeCreatorManager bSTNodeCreatorManager, C1F2C c1f2c, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l2 = bSTNodeCreatorManager;
        this.l1 = c1f2c;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(AlphaVideoPendant alphaVideoPendant, C1FPV c1fpv, RelativeLayout relativeLayout, int i) {
        super(1);
        this.$t = i;
        this.l2 = alphaVideoPendant;
        this.l1 = c1fpv;
        this.l0 = relativeLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS272S0300000_50(C2325841FuF c2325841FuF, C2325751Fu6 c2325751Fu6, InterfaceC2326041FuZ interfaceC2326041FuZ, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2325841FuF;
        this.l1 = c2325751Fu6;
        this.l0 = interfaceC2326041FuZ;
    }
}
