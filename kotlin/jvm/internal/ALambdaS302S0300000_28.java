package kotlin.jvm.internal;

import X.C0XH9;
import X.C1310040k5P;
import X.C1331910keg;
import X.C1341410ku0;
import X.C5619020w;
import X.InterfaceC1319840kLD;
import X.InterfaceC1319850kLE;
import X.InterfaceC1340790kt0;
import X.InterfaceC1341570kuG;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.mention.list.adapter.MentionListAdapter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.mix.playback.MixPlaybackViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderScrollViewHolder;
import com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import com.ss.android.ugc.aweme.o.collect.core.CollectViewModel;
import com.ss.android.ugc.aweme.o.collect.util.CollectEventDispatcher;
import com.ss.android.ugc.aweme.o.share.core.BaseSharePresenter;
import com.ss.android.ugc.aweme.o.share.core.ShareViewModel;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.module.TeenFeedDescModule;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.GeneralFeedRecyclerViewHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class ALambdaS302S0300000_28 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(Context context, Uri uri, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l2 = uri;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS302S0300000_28(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, CollectEventManager<InterfaceC1340790kt0> collectEventManager, Observer<C1341410ku0<InterfaceC1340790kt0>> observer) {
        super(0);
        this.$t = observer;
        this.l0 = lifecycleOwner;
        this.l2 = lifecycleOwner2;
        this.l1 = collectEventManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(RecordServiceBaseImpl recordServiceBaseImpl, Context context, RecordConfig recordConfig, int i) {
        super(0);
        this.$t = i;
        this.l2 = recordServiceBaseImpl;
        this.l0 = context;
        this.l1 = recordConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(MusicDetailHeaderScrollViewHolder musicDetailHeaderScrollViewHolder, FragmentActivity fragmentActivity, Music music, int i) {
        super(0);
        this.$t = i;
        this.l2 = musicDetailHeaderScrollViewHolder;
        this.l0 = fragmentActivity;
        this.l1 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(TeenFeedViewHolder teenFeedViewHolder, Aweme aweme, ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = teenFeedViewHolder;
        this.l0 = aweme;
        this.l1 = marginLayoutParams;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ContextCompat.startActivity((Context) aLambdaS302S0300000_28.l0, (Intent) aLambdaS302S0300000_28.l1, (Bundle) aLambdaS302S0300000_28.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ((RecordServiceBaseImpl) aLambdaS302S0300000_28.l2).startChooseMedia((Context) aLambdaS302S0300000_28.l0, (RecordConfig) aLambdaS302S0300000_28.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        AVRouterIntentParse.LIZ.LJIIIIZZ(false, (Context) aLambdaS302S0300000_28.l0, (Intent) aLambdaS302S0300000_28.l1, (Uri) aLambdaS302S0300000_28.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ((C0XH9) aLambdaS302S0300000_28.l0).onLoadMoreResult((ArrayList) aLambdaS302S0300000_28.l1, ((MixPlaybackViewModel) aLambdaS302S0300000_28.l2).f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ((MusicDetailHeaderScrollViewHolder) aLambdaS302S0300000_28.l2).e.al1((FragmentActivity) aLambdaS302S0300000_28.l0, (Music) aLambdaS302S0300000_28.l1, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        if (!IPadMultiScreenDelegate.INSTANCE.LJIJJ(null)) {
            ((MusicDetailHeaderScrollViewHolder) aLambdaS302S0300000_28.l2).e.al1((FragmentActivity) aLambdaS302S0300000_28.l0, (Music) aLambdaS302S0300000_28.l1, false, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ((InterfaceC1341570kuG) aLambdaS302S0300000_28.l2).LIZIZ((Aweme) aLambdaS302S0300000_28.l1, (CollectAction) aLambdaS302S0300000_28.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS302S0300000_28.l0;
        if (lifecycleOwner != null) {
            ((CollectEventManager) aLambdaS302S0300000_28.l2).LIZIZ.observe(lifecycleOwner, (Observer) aLambdaS302S0300000_28.l1);
        } else {
            ((CollectEventManager) aLambdaS302S0300000_28.l2).LIZIZ.observeForever((Observer) aLambdaS302S0300000_28.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS302S0300000_28.l0;
        if (lifecycleOwner != null) {
            ((CollectEventManager) aLambdaS302S0300000_28.l2).LIZ.observe(lifecycleOwner, (Observer) aLambdaS302S0300000_28.l1);
        } else {
            ((CollectEventManager) aLambdaS302S0300000_28.l2).LIZ.observeForever((Observer) aLambdaS302S0300000_28.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ((Function0) aLambdaS302S0300000_28.l0).invoke();
        if (((RecyclerView) aLambdaS302S0300000_28.l1).hasPendingAdapterUpdates()) {
            C1310040k5P.LIZIZ("GeneralFeedRecyclerViewHelper", "scrollTop hasPendingAdapterUpdates in ScrollTopLayoutChangeListener");
            return Boolean.FALSE;
        }
        GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper = (GeneralFeedRecyclerViewHelper) aLambdaS302S0300000_28.l2;
        RecyclerView recyclerView = (RecyclerView) aLambdaS302S0300000_28.l1;
        generalFeedRecyclerViewHelper.getClass();
        if (!GeneralFeedRecyclerViewHelper.LIZLLL(recyclerView, true, 0)) {
            C1310040k5P.LIZIZ("GeneralFeedRecyclerViewHelper", "scrollTop stop at wrong position in ScrollTopLayoutChangeListener");
            return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kSs] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        final Context context = ((FrameLayout) aLambdaS302S0300000_28.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final BulletContainerView bulletContainerView = (BulletContainerView) aLambdaS302S0300000_28.l1;
        final ?? r1 = new IEvent() { // from class: X.0kSs
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "notifyBottomBtnClick";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("isInstalled", Integer.valueOf(ToolUtils.isInstalledApp(context, "com.ss.android.article.news") ? 1 : 0));
                return jSONObject;
            }
        };
        if (bulletContainerView != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: X.0kSt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    bulletContainerView.onEvent(r1);
                }
            });
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_daoliu_button_click", (JSONObject) aLambdaS302S0300000_28.l2, "com.ss.android.ugc.aweme.feed.quick.helper.FeedHalfScreenDiversionHelper", "com.ss.android.ugc.aweme.feed.quick.helper.FeedHalfScreenDiversionHelper$onContentViewLoadFinish$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        String str;
        Aweme aweme = (Aweme) aLambdaS302S0300000_28.l0;
        User user = (User) aLambdaS302S0300000_28.l1;
        C1331910keg c1331910keg = ((MentionListAdapter) aLambdaS302S0300000_28.l2).K;
        if (c1331910keg != null && c1331910keg.b) {
            str = "mention_video";
        } else {
            str = "inner_message_mention";
        }
        C5619020w.LIZ(aweme, user, str, "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ((BaseCollectPresenter) aLambdaS302S0300000_28.l2).LJJIJL((QModel) aLambdaS302S0300000_28.l0, (InterfaceC1319840kLD) aLambdaS302S0300000_28.l1);
        BaseCollectPresenter baseCollectPresenter = (BaseCollectPresenter) aLambdaS302S0300000_28.l2;
        CollectViewModel collectViewModel = baseCollectPresenter.i;
        if (collectViewModel != null) {
            InterfaceC1341570kuG interfaceC1341570kuGLJJIJ = baseCollectPresenter.LJJIJ();
            CollectEventDispatcher collectEventDispatcher = collectViewModel.e;
            if (interfaceC1341570kuGLJJIJ == null) {
                collectEventDispatcher.getClass();
            } else if (((ArrayList) collectEventDispatcher.LIZ).contains(interfaceC1341570kuGLJJIJ)) {
                ((ArrayList) collectEventDispatcher.LIZ).remove(interfaceC1341570kuGLJJIJ);
            }
        }
        baseCollectPresenter.g = null;
        baseCollectPresenter.h = null;
        baseCollectPresenter.i = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ((BaseSharePresenter) aLambdaS302S0300000_28.l2).LJJIJIIJIL((QModel) aLambdaS302S0300000_28.l0, (InterfaceC1319850kLE) aLambdaS302S0300000_28.l1);
        BaseSharePresenter baseSharePresenter = (BaseSharePresenter) aLambdaS302S0300000_28.l2;
        ShareViewModel shareViewModel = baseSharePresenter.i;
        if (shareViewModel != null) {
            shareViewModel.e.getClass();
        }
        baseSharePresenter.g = null;
        baseSharePresenter.h = null;
        baseSharePresenter.i = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS302S0300000_28 aLambdaS302S0300000_28) {
        ((TeenFeedViewHolder) aLambdaS302S0300000_28.l2).S.setVisibility(0);
        TeenFeedDescModule teenFeedDescModule = ((TeenFeedViewHolder) aLambdaS302S0300000_28.l2).p1;
        if (teenFeedDescModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedDescModule");
            teenFeedDescModule = null;
        }
        TeenFeedViewHolder teenFeedViewHolder = (TeenFeedViewHolder) aLambdaS302S0300000_28.l2;
        teenFeedDescModule.LJIIZILJ(teenFeedViewHolder.b, (Aweme) aLambdaS302S0300000_28.l0, teenFeedViewHolder.c, teenFeedViewHolder.z);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aLambdaS302S0300000_28.l1;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = UnitUtils.dp2px(6.0d);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((TeenFeedViewHolder) aLambdaS302S0300000_28.l2).U, (ViewGroup.MarginLayoutParams) aLambdaS302S0300000_28.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(FrameLayout frameLayout, BulletContainerView bulletContainerView, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = frameLayout;
        this.l1 = bulletContainerView;
        this.l2 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS302S0300000_28(C0XH9 c0xh9, C0XH9<Aweme> c0xh92, ArrayList<Aweme> arrayList, MixPlaybackViewModel mixPlaybackViewModel) {
        super(0);
        this.$t = mixPlaybackViewModel;
        this.l0 = c0xh9;
        this.l1 = c0xh92;
        this.l2 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(Context context, Intent intent, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = intent;
        this.l2 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS302S0300000_28(Function0 function0, Function0<Unit> function02, RecyclerView recyclerView, GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper) {
        super(0);
        this.$t = generalFeedRecyclerViewHelper;
        this.l0 = function0;
        this.l1 = function02;
        this.l2 = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(Aweme aweme, User user, MentionListAdapter mentionListAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = user;
        this.l2 = mentionListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(InterfaceC1341570kuG interfaceC1341570kuG, Aweme aweme, CollectAction collectAction, int i) {
        super(0);
        this.$t = i;
        this.l2 = interfaceC1341570kuG;
        this.l1 = aweme;
        this.l0 = collectAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(BaseSharePresenter baseSharePresenter, QModel qModel, InterfaceC1319850kLE interfaceC1319850kLE, int i) {
        super(0);
        this.$t = i;
        this.l2 = baseSharePresenter;
        this.l0 = qModel;
        this.l1 = interfaceC1319850kLE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS302S0300000_28(BaseCollectPresenter baseCollectPresenter, QModel qModel, InterfaceC1319840kLD interfaceC1319840kLD, int i) {
        super(0);
        this.$t = i;
        this.l2 = baseCollectPresenter;
        this.l0 = qModel;
        this.l1 = interfaceC1319840kLD;
    }
}
