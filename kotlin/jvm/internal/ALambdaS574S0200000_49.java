package kotlin.jvm.internal;

import X.AbstractC1023460cdB;
import X.AbstractC2274071Dsw;
import X.C0DZ4;
import X.C0Z7D;
import X.C1029870cnW;
import X.C1322390kPK;
import X.C1334550kiw;
import X.C1E1J;
import X.C1E26;
import X.C1EK5;
import X.C1EKA;
import X.C1IMN;
import X.C1IUN;
import X.C2269391DlO;
import X.C2271771DpE;
import X.C2271821DpJ;
import X.C2282591EFy;
import X.C2295591EmY;
import X.C530420KkP;
import X.C562600LvD;
import X.C714000Rsp;
import X.C786720Ump;
import X.InterfaceC1296520jjb;
import X.InterfaceC1334580kiz;
import X.InterfaceC2271941DpV;
import X.InterfaceC2279041E2h;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.alibaba.gaiax.render.view.basic.GXImageView;
import com.bytedance.als.dsl.AlsVMContainer;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.format.live.feedcard.cloudplay.FormatLiveCloudFeedCard;
import com.bytedance.android.format.live.rips.interaction.edit.tools.FormatLiveEditToolsUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainSubtitleUI;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerLogic;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.format.utils.openingchat.OpeningChatPopupPresenter;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SceneSafeLifecycleDispatcher;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.AbstractSchemaFromDolphin;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.SchemaFromDolphinInNative;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVisionSearchEntrancePresenter;
import com.ss.android.ugc.aweme.main.guide.LuckyBagGuideView;
import com.ss.android.ugc.aweme.property.ToolsBtmSDKAbRevert;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.RecordPageAbilityDelegate;
import com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordPageAbilityDelegate;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.base.NLEVideoTrackAdapter;
import com.ss.android.ugc.aweme.visionsearch.model.data.PageModel;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.PageFragmentViewModel;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.editor.track.maintrack.TrimTrackScrollerHelper;
import com.tt.miniapp.card.MiniAppCardClient;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;

/* loaded from: classes46.dex */
public class ALambdaS574S0200000_49 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(C2269391DlO c2269391DlO, AbstractSchemaFromDolphin abstractSchemaFromDolphin, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2269391DlO;
        this.l1 = abstractSchemaFromDolphin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(C2269391DlO c2269391DlO, SchemaFromDolphinInNative schemaFromDolphinInNative, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2269391DlO;
        this.l1 = schemaFromDolphinInNative;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(AbstractC2274071Dsw abstractC2274071Dsw, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC2274071Dsw;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(C1EK5 c1ek5, NLEVideoTrackAdapter nLEVideoTrackAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1ek5;
        this.l1 = nLEVideoTrackAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(C1IMN c1imn, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1imn;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(Fragment fragment, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragment;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(GXImageView gXImageView, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = gXImageView;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(AlsVMContainer alsVMContainer, Scene scene, int i) {
        super(0);
        this.$t = i;
        this.l1 = alsVMContainer;
        this.l0 = scene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS574S0200000_49(LiveState liveState, LiveState<T> liveState2, LiveState<T>.a aVar) {
        super(0);
        this.$t = aVar;
        this.l1 = liveState;
        this.l0 = liveState2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(FormatLiveCloudFeedCard formatLiveCloudFeedCard, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatLiveCloudFeedCard;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(SceneSafeLifecycleDispatcher sceneSafeLifecycleDispatcher, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = sceneSafeLifecycleDispatcher;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(AbstractSchemaFromDolphin abstractSchemaFromDolphin, C2269391DlO c2269391DlO, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractSchemaFromDolphin;
        this.l0 = c2269391DlO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter, C1334550kiw c1334550kiw, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedBottomVisionSearchEntrancePresenter;
        this.l0 = c1334550kiw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS574S0200000_49(RecordPageAbilityDelegate recordPageAbilityDelegate, RecordPageAbilityDelegate recordPageAbilityDelegate2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = recordPageAbilityDelegate;
        this.l0 = recordPageAbilityDelegate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate, AbstractC2274071Dsw abstractC2274071Dsw, int i) {
        super(0);
        this.$t = i;
        this.l1 = sCRecordPageAbilityDelegate;
        this.l0 = abstractC2274071Dsw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS574S0200000_49(SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate, SCRecordPageAbilityDelegate sCRecordPageAbilityDelegate2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = sCRecordPageAbilityDelegate;
        this.l0 = sCRecordPageAbilityDelegate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS574S0200000_49(AsyncBindManager asyncBindManager, AsyncBindManager<T> asyncBindManager2, RecyclerView recyclerView) {
        super(0);
        this.$t = recyclerView;
        this.l1 = asyncBindManager;
        this.l0 = asyncBindManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(TrimTrackScrollerHelper trimTrackScrollerHelper, RecyclerView recyclerView, int i) {
        super(0);
        this.$t = i;
        this.l1 = trimTrackScrollerHelper;
        this.l0 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(MiniAppCardClient miniAppCardClient, Surface surface, int i) {
        super(0);
        this.$t = i;
        this.l1 = miniAppCardClient;
        this.l0 = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(Function1 function1, CheckResult checkResult, int i) {
        super(0);
        this.$t = i;
        this.l0 = function1;
        this.l1 = checkResult;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        super/*android.widget.ImageView*/.draw((Canvas) aLambdaS574S0200000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        ((Function1) aLambdaS574S0200000_49.l0).invoke((CheckResult) aLambdaS574S0200000_49.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        ((Fragment) aLambdaS574S0200000_49.l1).startActivity((Intent) aLambdaS574S0200000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        ((AbstractSchemaFromDolphin) aLambdaS574S0200000_49.l1).LJII((C2269391DlO) aLambdaS574S0200000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        ((LiveState) aLambdaS574S0200000_49.l1).LJFF((LiveState.a) aLambdaS574S0200000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        if (C530420KkP.LIZ()) {
            ((SceneSafeLifecycleDispatcher) aLambdaS574S0200000_49.l1).LIZ.LIZIZ((Bundle) aLambdaS574S0200000_49.l0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("onSaveInstanceState must run on ui thread");
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        ((AbstractC2274071Dsw) aLambdaS574S0200000_49.l1).getClass();
        ((Activity) aLambdaS574S0200000_49.l0).finishAfterTransition();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        C2269391DlO c2269391DlO = (C2269391DlO) aLambdaS574S0200000_49.l0;
        C1029870cnW.LIZIZ(c2269391DlO.LIZ, c2269391DlO.LIZJ);
        AbstractSchemaFromDolphin abstractSchemaFromDolphin = (AbstractSchemaFromDolphin) aLambdaS574S0200000_49.l1;
        Function0<Unit> function0 = ((C2269391DlO) aLambdaS574S0200000_49.l0).LJFF;
        abstractSchemaFromDolphin.getClass();
        AbstractSchemaFromDolphin.LIZJ(function0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        return LayoutInflater.from((Context) aLambdaS574S0200000_49.l0).inflate(R.layout.__res_0x7f0d155a, (LuckyBagGuideView) aLambdaS574S0200000_49.l1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        BtmSDK.INSTANCE.registerBtmPageOnCreate(((RecordPageAbilityDelegate) aLambdaS574S0200000_49.l1).a, "a1128.b27683", (String) ((Ref.ObjectRef) aLambdaS574S0200000_49.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        Window window = ((SCRecordPageAbilityDelegate) aLambdaS574S0200000_49.l1).a.getWindow();
        if (window != null) {
            window.setSoftInputMode(((AbstractC2274071Dsw) aLambdaS574S0200000_49.l0).b.LIZLLL);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        ((TrimTrackScrollerHelper) aLambdaS574S0200000_49.l1).LIZ((RecyclerView) aLambdaS574S0200000_49.l0, 0, Integer.MIN_VALUE);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        return ((KProperty1) aLambdaS574S0200000_49.l0).get(((StateContainer) aLambdaS574S0200000_49.l1).getState());
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        ((MiniAppCardClient) aLambdaS574S0200000_49.l1).logInfo("onSurfaceDestroyed");
        ((MiniAppCardClient) aLambdaS574S0200000_49.l1).surfaceHolder.surfaceDestroyed((Surface) aLambdaS574S0200000_49.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        HSImageView hSImageView = ((FormatLiveCloudFeedCard) aLambdaS574S0200000_49.l1).G;
        if (hSImageView != null) {
            hSImageView.setImageBitmap((Bitmap) aLambdaS574S0200000_49.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkSceneClass error: found ");
        Class<? extends Scene> cls = ((AlsVMContainer) aLambdaS574S0200000_49.l1).e;
        if (cls != null) {
            name = cls.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(" instead of ");
        sb.append(((Scene) aLambdaS574S0200000_49.l0).getClass().getName());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        Object animatedValue = ((ValueAnimator) aLambdaS574S0200000_49.l0).getAnimatedValue();
        float fLIZJ = 0.0f;
        if (animatedValue != null) {
            fLIZJ = C0DZ4.LIZJ(0.0f, animatedValue);
        }
        C1E26 c1e26LJ = ((OpeningChatPopupPresenter) aLambdaS574S0200000_49.l1).LIZ.LJ();
        if (c1e26LJ != null) {
            c1e26LJ.setAlpha(fLIZJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        C2269391DlO c2269391DlO = (C2269391DlO) aLambdaS574S0200000_49.l0;
        C1029870cnW.LIZIZ(c2269391DlO.LIZ, c2269391DlO.LIZJ);
        SchemaFromDolphinInNative schemaFromDolphinInNative = (SchemaFromDolphinInNative) aLambdaS574S0200000_49.l1;
        Function0<Unit> function0 = ((C2269391DlO) aLambdaS574S0200000_49.l0).LJFF;
        schemaFromDolphinInNative.getClass();
        AbstractSchemaFromDolphin.LIZJ(function0);
        ((SchemaFromDolphinInNative) aLambdaS574S0200000_49.l1).LIZLLL().LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        Activity activity = (Activity) ((WeakReference) aLambdaS574S0200000_49.l0).get();
        if (activity != null) {
            activity.finish();
        }
        ((C2282591EFy) aLambdaS574S0200000_49.l1).LIZIZ = null;
        Disposable disposable = C786720Ump.LIZ;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = C786720Ump.LIZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            C786720Ump.LIZ = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        String str;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        VideoRecordNewActivity videoRecordNewActivity = ((SCRecordPageAbilityDelegate) aLambdaS574S0200000_49.l1).a;
        if (((Boolean) ToolsBtmSDKAbRevert.LIZ.getValue()).booleanValue()) {
            str = "a1128.b154039";
        } else {
            str = "a1128.b27683";
        }
        btmSDK.registerBtmPageOnCreate(videoRecordNewActivity, str, (String) ((Ref.ObjectRef) aLambdaS574S0200000_49.l0).element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        String str;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        VideoRecordNewActivity videoRecordNewActivity = ((SCRecordPageAbilityDelegate) aLambdaS574S0200000_49.l1).a;
        if (((Boolean) ToolsBtmSDKAbRevert.LIZ.getValue()).booleanValue()) {
            str = "a1128.b154039";
        } else {
            str = "a1128.b27683";
        }
        btmSDK.registerBtmPageOnCreate(videoRecordNewActivity, str, (String) ((Ref.ObjectRef) aLambdaS574S0200000_49.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        CachalotLayoutManager cachalotLayoutManager;
        if (((AsyncBindManager) aLambdaS574S0200000_49.l1).LIZIZ()) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) aLambdaS574S0200000_49.l0).getLayoutManager();
            if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
                cachalotLayoutManager.LJIJI(((AsyncBindManager) aLambdaS574S0200000_49.l1).LJIILJJIL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        View view = ((MiniAppCardClient) aLambdaS574S0200000_49.l1).mockView;
        if (view != null) {
            MiniAppCardClient miniAppCardClient = (MiniAppCardClient) aLambdaS574S0200000_49.l1;
            Surface surface = (Surface) aLambdaS574S0200000_49.l0;
            miniAppCardClient.logInfo("resumeCast");
            miniAppCardClient.getCanvasRenderer().addExtraSurfaceToBlit(view, surface, miniAppCardClient.mWidth, miniAppCardClient.mHeight, miniAppCardClient.mCastFps);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        if (((Boolean) aLambdaS574S0200000_49.l0).booleanValue()) {
            ((FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1).setLoadingVisibility(true);
            FormatLiveExplainSubtitleUI formatLiveExplainSubtitleUI = (FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1;
            formatLiveExplainSubtitleUI.curExplainSubtitle = "";
            TextView textView = formatLiveExplainSubtitleUI.tvExplainSubtitle;
            if (textView != null) {
                textView.setText("");
            }
        } else {
            ((FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1).setLoadingVisibility(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logic.coverCardContent, ");
        sb.append((Map) aLambdaS574S0200000_49.l0);
        C1322390kPK.LIZ("VIEW_ACT", StringBuilderCache.release(sb));
        ((FormatLiveComponentContentPlayerLogic) aLambdaS574S0200000_49.l1).setState(new ALambdaS907S0100000_23((Map) aLambdaS574S0200000_49.l0, (Map<String, ? extends Object>) 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        Object animatedValue = ((ValueAnimator) aLambdaS574S0200000_49.l0).getAnimatedValue();
        float fLIZJ = 0.0f;
        if (animatedValue != null) {
            fLIZJ = C0DZ4.LIZJ(0.0f, animatedValue);
        }
        C1E26 c1e26LIZ = ((OpeningChatPopupPresenter) aLambdaS574S0200000_49.l1).LIZ();
        if (c1e26LIZ != null) {
            c1e26LIZ.setScaleX(fLIZJ);
        }
        C1E26 c1e26LIZ2 = ((OpeningChatPopupPresenter) aLambdaS574S0200000_49.l1).LIZ();
        if (c1e26LIZ2 != null) {
            c1e26LIZ2.setScaleY(fLIZJ);
        }
        C1E26 c1e26LIZ3 = ((OpeningChatPopupPresenter) aLambdaS574S0200000_49.l1).LIZ();
        if (c1e26LIZ3 != null) {
            c1e26LIZ3.setAlpha(fLIZJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS574S0200000_49 r7) {
        /*
            java.lang.Object r0 = r7.l1
            X.1IMN r0 = (X.C1IMN) r0
            r6 = 0
            if (r0 == 0) goto L5e
            X.1EtT r1 = r0.LIZ()
            if (r1 == 0) goto L5e
            java.lang.Object r0 = r7.l0
            android.content.Context r0 = (android.content.Context) r0
            com.larus.business.markdown.api.model.CustomMarkDownInfo r0 = r1.LIZ(r0)
            if (r0 == 0) goto L5e
            com.larus.business.markdown.api.model.CodeBlockConfig r1 = r0.LJIL
            if (r1 == 0) goto L5f
            java.lang.Integer r0 = r1.getCornerRadius()
            if (r0 == 0) goto L5f
            int r0 = r0.intValue()
            float r5 = (float) r0
        L26:
            r4 = 0
            if (r1 == 0) goto L5a
            java.lang.Integer r0 = r1.getBlockBorderWidth()
            if (r0 == 0) goto L5a
            int r3 = r0.intValue()
        L33:
            java.lang.Integer r6 = r1.getBlockBorderColor()
        L37:
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            r2.<init>()
            java.lang.Object r1 = r7.l0
            android.content.Context r1 = (android.content.Context) r1
            r2.setShape(r4)
            r2.setCornerRadius(r5)
            r0 = 2131099720(0x7f060048, float:1.7811801E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setColor(r0)
            if (r6 == 0) goto L59
            int r0 = r6.intValue()
            r2.setStroke(r3, r0)
        L59:
            return r2
        L5a:
            r3 = 0
            if (r1 == 0) goto L37
            goto L33
        L5e:
            r1 = r6
        L5f:
            r5 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS574S0200000_49.invoke$21(kotlin.jvm.internal.ALambdaS574S0200000_49):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        C1EK5 c1ek5 = (C1EK5) aLambdaS574S0200000_49.l0;
        if (c1ek5 != null) {
            Iterator it = ((ArrayList) ((NLEVideoTrackAdapter) aLambdaS574S0200000_49.l1).a).iterator();
            int size = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1EKA c1eka = (C1EKA) it.next();
                if (Intrinsics.areEqual(c1eka, c1ek5.LIZJ)) {
                    size += c1ek5.LIZ;
                    break;
                }
                size += c1eka.LJI.size();
            }
            Integer numValueOf = Integer.valueOf(size);
            if (numValueOf != null) {
                ((NLEVideoTrackAdapter) aLambdaS574S0200000_49.l1).notifyItemChanged(numValueOf.intValue(), "update_frame");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        RecyclerView.Adapter adapter;
        try {
            if (((C0Z7D) aLambdaS574S0200000_49.l0).LIZ.invoke().booleanValue()) {
                RecyclerView.RecycledViewPool recycledViewPool = ((C2295591EmY) aLambdaS574S0200000_49.l1).d.getRecycledViewPool();
                Intrinsics.checkNotNullExpressionValue(recycledViewPool, "getRecycledViewPool(...)");
                if (recycledViewPool.getRecycledViewCount(((C2295591EmY) aLambdaS574S0200000_49.l1).c) == 0 && (adapter = ((C2295591EmY) aLambdaS574S0200000_49.l1).d.getAdapter()) != null) {
                    C2295591EmY c2295591EmY = (C2295591EmY) aLambdaS574S0200000_49.l1;
                    RecyclerView.ViewHolder viewHolderCreateViewHolder = adapter.createViewHolder(c2295591EmY.d, c2295591EmY.c);
                    if (viewHolderCreateViewHolder != null) {
                        recycledViewPool.putRecycledView(viewHolderCreateViewHolder);
                    }
                }
            }
            ((C2295591EmY) aLambdaS574S0200000_49.l1).LJI();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ((C2295591EmY) aLambdaS574S0200000_49.l1).LJI();
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        String title;
        SingleSong singleSong = (SingleSong) aLambdaS574S0200000_49.l0;
        String title2 = null;
        if (singleSong != null) {
            title = singleSong.getTitle();
        } else {
            title = null;
        }
        if (title != null && title.length() != 0) {
            TextView musicNameTv = ((FormatLiveEditToolsUI) aLambdaS574S0200000_49.l1).getMusicNameTv();
            if (musicNameTv != null) {
                SingleSong singleSong2 = (SingleSong) aLambdaS574S0200000_49.l0;
                if (singleSong2 != null) {
                    title2 = singleSong2.getTitle();
                }
                musicNameTv.setText(title2);
            }
        } else {
            TextView musicNameTv2 = ((FormatLiveEditToolsUI) aLambdaS574S0200000_49.l1).getMusicNameTv();
            if (musicNameTv2 != null) {
                musicNameTv2.setText("音乐");
            }
        }
        TextView musicNameTv3 = ((FormatLiveEditToolsUI) aLambdaS574S0200000_49.l1).getMusicNameTv();
        if (musicNameTv3 != null) {
            musicNameTv3.setSelected(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        final FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter = (FeedBottomVisionSearchEntrancePresenter) aLambdaS574S0200000_49.l1;
        C1334550kiw c1334550kiw = (C1334550kiw) aLambdaS574S0200000_49.l0;
        String strLJIIIIZZ = null;
        InterfaceC2271941DpV interfaceC2271941DpV = null;
        if (!NetworkUtils.isNetworkAvailable(feedBottomVisionSearchEntrancePresenter.getQContext().context())) {
            if (C2271821DpJ.LJIIJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toastApi");
            }
            InterfaceC2271941DpV interfaceC2271941DpV2 = C2271821DpJ.LJIIJ;
            if (interfaceC2271941DpV2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toastApi");
            } else {
                interfaceC2271941DpV = interfaceC2271941DpV2;
            }
            interfaceC2271941DpV.LIZ(feedBottomVisionSearchEntrancePresenter.getQContext().context());
        } else {
            String strLIZ = c1334550kiw.LIZJ;
            if (strLIZ == null && (strLIZ = C2271821DpJ.LJFF().LIZ(c1334550kiw.LIZIZ)) == null) {
                strLIZ = "";
            }
            C2271771DpE.LIZIZ(c1334550kiw, feedBottomVisionSearchEntrancePresenter.LJJJJLI());
            AbstractC1023460cdB<?, ?> abstractC1023460cdBLIZLLL = C1IUN.LIZJ.LIZLLL(new PageFragmentViewModel(new PageModel(null, "", feedBottomVisionSearchEntrancePresenter.LJJJJLI(), strLIZ, 0, c1334550kiw.LIZ, true, "", null)).a, new ArrayList(), false);
            if (abstractC1023460cdBLIZLLL instanceof InterfaceC1334580kiz) {
                feedBottomVisionSearchEntrancePresenter.w = (InterfaceC1334580kiz) abstractC1023460cdBLIZLLL;
            }
            C562600LvD.LIZ = abstractC1023460cdBLIZLLL;
            C2271821DpJ.LIZ().LJFF();
            Bundle bundle = new Bundle();
            bundle.putString("video_from", "from_visual_search_result");
            bundle.putString("refer", "visual_search_result");
            bundle.putInt("page_type", 18);
            bundle.putString("VS_SESSION_ID", feedBottomVisionSearchEntrancePresenter.LJJJJLI());
            bundle.putString("VS_ENTRANCE_TYPE", "trending_line");
            bundle.putString("VS_ENTER_FROM", "vision_search_result");
            bundle.putSerializable("VS_GROUP_ID", strLIZ);
            bundle.putString("live_enter_method", "live_cell");
            InterfaceC1334580kiz interfaceC1334580kiz = feedBottomVisionSearchEntrancePresenter.w;
            if (interfaceC1334580kiz != null) {
                strLJIIIIZZ = interfaceC1334580kiz.LJIIIIZZ();
            }
            bundle.putString("search_id", strLJIIIIZZ);
            DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
            Context context = feedBottomVisionSearchEntrancePresenter.getQContext().context();
            InterfaceC1296520jjb interfaceC1296520jjb = new InterfaceC1296520jjb() { // from class: X.0kiy
                @Override // X.InterfaceC1296520jjb
                public final void LIZ(final Aweme aweme) {
                    final String strLJIIIIZZ2;
                    if (aweme == null) {
                        return;
                    }
                    final FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter2 = feedBottomVisionSearchEntrancePresenter;
                    InterfaceC1334580kiz interfaceC1334580kiz2 = feedBottomVisionSearchEntrancePresenter2.w;
                    InterfaceC1334560kix interfaceC1334560kix = null;
                    if (interfaceC1334580kiz2 != null) {
                        strLJIIIIZZ2 = interfaceC1334580kiz2.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ2 = null;
                    }
                    feedBottomVisionSearchEntrancePresenter2.w = null;
                    Task.call(new Callable() { // from class: X.1DpF
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C19904312nW c19904312nW = new C19904312nW();
                            c19904312nW.LIZJ("group_id", aweme.getAid());
                            c19904312nW.LIZJ("vs_session_id", feedBottomVisionSearchEntrancePresenter2.LJJJJLI());
                            C2271821DpJ.LIZ().LJFF();
                            c19904312nW.LIZJ("vs_entrance_type", "trending_line");
                            c19904312nW.LIZJ("search_id", strLJIIIIZZ2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_video_exit", c19904312nW.LIZ, "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVisionSearchEntrancePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVisionSearchEntrancePresenter$onVideoDetailPageExit$1", "call", "()V", "0");
                            return Unit.INSTANCE;
                        }
                    }, MobClickHelper.getExecutorService());
                    InterfaceC1334560kix interfaceC1334560kix2 = feedBottomVisionSearchEntrancePresenter.s;
                    if (interfaceC1334560kix2 != null) {
                        interfaceC1334560kix = interfaceC1334560kix2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("enterVisionSearchInterface");
                    }
                    interfaceC1334560kix.LIZIZ();
                }
            };
            detailFeedManager.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            DetailFeedManager.LIZ().launchDetailActivity(context, bundle, interfaceC1296520jjb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS574S0200000_49 aLambdaS574S0200000_49) {
        boolean z = true;
        if (((C714000Rsp) aLambdaS574S0200000_49.l0).LIZ.length() == 0) {
            InterfaceC2279041E2h typerService = ((FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1).getTyperService();
            if (typerService != null) {
                typerService.LIZLLL(((FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1).subtitleId);
            }
            FormatLiveExplainSubtitleUI formatLiveExplainSubtitleUI = (FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1;
            formatLiveExplainSubtitleUI.curExplainSubtitle = "";
            TextView textView = formatLiveExplainSubtitleUI.tvExplainSubtitle;
            if (textView != null) {
                textView.setText("");
            }
        } else {
            ((FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1).setLoadingVisibility(false);
            FormatLiveExplainSubtitleUI formatLiveExplainSubtitleUI2 = (FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1;
            formatLiveExplainSubtitleUI2.curExplainSubtitle = ((C714000Rsp) aLambdaS574S0200000_49.l0).LIZ;
            InterfaceC2279041E2h typerService2 = formatLiveExplainSubtitleUI2.getTyperService();
            if (typerService2 != null) {
                typerService2.LIZLLL(((FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1).subtitleId);
            }
            ((FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1).subtitleId = String.valueOf(System.currentTimeMillis());
            FormatLiveExplainSubtitleUI formatLiveExplainSubtitleUI3 = (FormatLiveExplainSubtitleUI) aLambdaS574S0200000_49.l1;
            String str = ((C714000Rsp) aLambdaS574S0200000_49.l0).LIZ;
            String str2 = formatLiveExplainSubtitleUI3.subtitleId;
            C1E1J value = formatLiveExplainSubtitleUI3.getUiState().getValue();
            if (value != null) {
                z = value.b;
            }
            formatLiveExplainSubtitleUI3.handleNewExplainSubtitle(str, str2, z);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS574S0200000_49(WeakReference weakReference, WeakReference<FragmentActivity> weakReference2, C2282591EFy c2282591EFy) {
        super(0);
        this.$t = c2282591EFy;
        this.l0 = weakReference;
        this.l1 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(Context context, LuckyBagGuideView luckyBagGuideView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = luckyBagGuideView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS574S0200000_49(Map map, Map<String, ? extends Object> map2, FormatLiveComponentContentPlayerLogic formatLiveComponentContentPlayerLogic) {
        super(0);
        this.$t = formatLiveComponentContentPlayerLogic;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(C0Z7D c0z7d, C2295591EmY c2295591EmY, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0z7d;
        this.l1 = c2295591EmY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(ValueAnimator valueAnimator, OpeningChatPopupPresenter openingChatPopupPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = valueAnimator;
        this.l1 = openingChatPopupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(C714000Rsp c714000Rsp, FormatLiveExplainSubtitleUI formatLiveExplainSubtitleUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = c714000Rsp;
        this.l1 = formatLiveExplainSubtitleUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS574S0200000_49(KProperty1 kProperty1, KProperty1<? super STATE, ? extends V> kProperty12, StateContainer<STATE> stateContainer) {
        super(0);
        this.$t = stateContainer;
        this.l0 = kProperty1;
        this.l1 = kProperty12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(SingleSong singleSong, FormatLiveEditToolsUI formatLiveEditToolsUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = singleSong;
        this.l1 = formatLiveEditToolsUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS574S0200000_49(Boolean bool, FormatLiveExplainSubtitleUI formatLiveExplainSubtitleUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = bool;
        this.l1 = formatLiveExplainSubtitleUI;
    }
}
