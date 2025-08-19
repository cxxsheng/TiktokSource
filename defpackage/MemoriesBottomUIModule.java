package defpackage;

import X.C0USA;
import X.C1387700m6f;
import X.C736230Sna;
import X.ViewOnTouchListenerC1302204wT;
import Y.ACListenerS18S0300000_17;
import Y.ACListenerS41S0200000_29;
import Y.AObserverS235S0100000_1;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryBottomUIOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class MemoriesBottomUIModule extends DetailFeedQUIModule<MemoriesFeedParams> {
    public ViewGroup d;
    public ViewGroup e;
    public View f;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MemoriesBottomUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 0;
    }

    /* renamed from: MemoriesBottomUIModule$presenter$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, MemoriesBottomUIModule.class, "bind", "bind()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = this.receiver;
            obj.getClass();
            EventBusWrapper.register(obj);
        }
    }

    /* renamed from: MemoriesBottomUIModule$presenter$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, MemoriesBottomUIModule.class, "unbind", "unbind()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = this.receiver;
            obj.getClass();
            EventBusWrapper.unregister(obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new DetailFeedQPresenter<MemoriesFeedParams>(this.a, new AnonymousClass1(this), new AnonymousClass2(this)) { // from class: X.0m55
            public static final int c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
            public final Function0<Unit> a;
            public final Function0<Unit> b;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                this.b.invoke();
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
            public final void onFirstBind(QModel qModel) {
                FeedItemFragmentVM feedVM;
                QLiveData<Pair<Integer, Boolean>> qLiveData;
                IFeedViewHolder currentViewHolderP = getDetailFeedContext().getFeedContext().getCurrentViewHolderP();
                if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.f6) != null) {
                    qLiveData.observe(getDetailFeedContext().getActivity(), new AObserverS235S0100000_1(this, 43));
                }
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                boolean z;
                ImageView imageView;
                super.onBind(qModel);
                if (qModel == null) {
                    return;
                }
                Aweme currentItem = getFeedContext().feedDataContext().getCurrentItem();
                boolean z2 = false;
                if ((currentItem instanceof LocalThemeVideoMemoryAweme) || ((currentItem instanceof PlaceholderAweme) && ((PlaceholderAweme) currentItem).getType() == PlaceholderAweme.StatusType.REQUEST_PERMISSION)) {
                    z = true;
                } else {
                    z = false;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dpz);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cks)) != null) {
                    if (z) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(c);
                        gradientDrawable.setCornerRadius(C736230Sna.LIZ(10.0f));
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                        imageView.setImageResource(R.drawable.__res_0x7f08291e);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(getView().getResources().getDrawable(R.drawable.__res_0x7f080c2e));
                        imageView.setImageResource(R.drawable.__res_0x7f08291d);
                    }
                }
                if ((currentItem instanceof PlaceholderAweme) && ((PlaceholderAweme) currentItem).getType() == PlaceholderAweme.StatusType.REQUEST_PERMISSION) {
                    z2 = true;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ckq);
                if (textView != null) {
                    if (z2) {
                        textView.setBackground(AppCompatResources.getDrawable(textView.getContext(), R.drawable.__res_0x7f08059a));
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f061bec));
                    } else {
                        textView.setBackground(AppCompatResources.getDrawable(textView.getContext(), R.drawable.__res_0x7f08059b));
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.white));
                    }
                }
                this.a.invoke();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
                Intrinsics.checkNotNullParameter(onBind, "onBind");
                Intrinsics.checkNotNullParameter(onUnbind, "onUnbind");
                this.a = onBind;
                this.b = onUnbind;
            }
        };
    }

    @Subscribe
    public final void onVideoEvent(C0USA event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            View view = getView();
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) throws Throwable {
        int i;
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        C1387700m6f.LIZ("memories MemoriesBottomUIModule:init");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (PastMemoryOptimize.LIZ()) {
            i = R.layout.__res_0x7f0d44a1;
        } else {
            i = R.layout.__res_0x7f0d44a0;
        }
        ViewGroup viewGroup = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.d = viewGroup2;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup2 = null;
        }
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.k46);
        ViewGroup viewGroup3 = this.d;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup3 = null;
        }
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.dm5);
        if (PastMemoryBottomUIOptimize.LIZ() && (view = this.f) != null) {
            view.setVisibility(0);
        }
        ViewGroup viewGroup4 = this.d;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup4 = null;
        }
        viewGroup4.setAlpha(0.0f);
        ViewGroup viewGroup5 = this.d;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.ckp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnTouchListenerC1302204wT(100L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0300000_17(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, context, 0));
        }
        ViewGroup viewGroup6 = this.d;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            viewGroup6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.cks);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ViewOnTouchListenerC1302204wT(100L));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS41S0200000_29(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 0));
        ViewGroup viewGroup7 = this.d;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
        } else {
            viewGroup = viewGroup7;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ckq);
        if (PastMemoryThemeVideo.LIZ() && !PastMemoryOptimize.LIZ()) {
            Intrinsics.checkNotNull(textView);
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) C736230Sna.LIZ(149.0f);
                textView.requestLayout();
            }
        }
        textView.setBackground(AppCompatResources.getDrawable(context, R.drawable.__res_0x7f08059b));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.white));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ViewOnTouchListenerC1302204wT(100L));
        Intrinsics.checkNotNull(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0200000_29(textView, this, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesBottomUIModule(int i, IDetailFeedContext<MemoriesFeedParams> detailFeedContext) {
        super(i, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleRootView");
            return null;
        }
        return viewGroup2;
    }
}
