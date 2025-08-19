package com.ss.android.ugc.incentive_publish.take_same_music;

import X.AbstractC1079860e69;
import X.C21629419e5;
import X.RunnableC21631319eO;
import Y.ACListenerS50S0100000_13;
import Y.AObserverS401S0200000_44;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_publish.take_same_music.TakeMusicPresenter;
import com.ss.ugc.aweme.AwemeLiteButtonStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class TakeMusicPresenter extends AbstractC1079860e69 {
    public ViewGroup a;
    public FeedItemFragmentVM b;
    public Aweme c;
    public AwemeLiteButtonStruct d;
    public boolean e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(573));
    public final RunnableC21631319eO g = new Runnable() { // from class: X.19eO
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            TakeMusicPresenter takeMusicPresenter = this.a;
            VideoItemParams videoItemParams = takeMusicPresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s-52735350(...)");
            takeMusicPresenter.tryShowModule(videoItemParams);
        }
    };

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        EventBusWrapper.unregister(this);
    }

    public final void dismiss() {
        ViewGroup viewGroup = this.a;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
        } else {
            viewGroup2 = viewGroup3;
        }
        TimonTransmit.android_view_View_removeCallbacks(viewGroup2, this.g);
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        if (i == 0) {
            T("single_song_task_button_show");
            return false;
        }
        return false;
    }

    @Subscribe
    public final void onVideoPublishEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 15) {
            this.e = true;
            dismiss();
        }
    }

    public final void T(String eventName) {
        String aid;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.c;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.take_same_music.TakeMusicPresenter", "com.ss.android.ugc.incentive_publish.take_same_music.TakeMusicPresenter", "sendEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.b = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS401S0200000_44(this, fragment, 3));
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        AwemeLiteStruct liteInfo;
        AwemeLiteStruct liteInfo2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (liteInfo = aweme.getLiteInfo()) != null && liteInfo.button != null && !this.e) {
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 == null || (liteInfo2 = aweme2.getLiteInfo()) == null || liteInfo2.musicCoverButton == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1079860e69
    public final void bind(VideoItemParams videoItemParams) {
        AwemeLiteButtonStruct awemeLiteButtonStruct;
        String str;
        String str2;
        String str3;
        AwemeLiteStruct liteInfo;
        super.bind(videoItemParams);
        EventBusWrapper.register(this);
        this.e = false;
        if (videoItemParams != null) {
            this.c = videoItemParams.getAweme();
            Aweme aweme = videoItemParams.getAweme();
            ViewGroup viewGroup = null;
            if (aweme != null && (liteInfo = aweme.getLiteInfo()) != null) {
                awemeLiteButtonStruct = liteInfo.button;
            } else {
                awemeLiteButtonStruct = null;
            }
            this.d = awemeLiteButtonStruct;
            this.a = (ViewGroup) getQuery().find(R.id.oix).view();
            TextView textView = (TextView) getQuery().find(R.id.tv_title).view();
            AwemeLiteButtonStruct awemeLiteButtonStruct2 = this.d;
            if (awemeLiteButtonStruct2 != null) {
                str = awemeLiteButtonStruct2.title;
            } else {
                str = null;
            }
            textView.setText(str);
            TextView textView2 = (TextView) getQuery().find(R.id._2cw_res_0x7f0ab87d).view();
            ImageView imageView = (ImageView) getQuery().find(R.id.kjo).view();
            AwemeLiteButtonStruct awemeLiteButtonStruct3 = this.d;
            if (awemeLiteButtonStruct3 != null && (str2 = awemeLiteButtonStruct3.rewardNum) != null && str2.length() != 0) {
                AwemeLiteButtonStruct awemeLiteButtonStruct4 = this.d;
                if (awemeLiteButtonStruct4 != null) {
                    str3 = awemeLiteButtonStruct4.rewardNum;
                } else {
                    str3 = null;
                }
                textView2.setText(str3);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f082330);
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
                textView2.setVisibility(0);
                imageView.setVisibility(0);
            } else {
                textView2.setVisibility(8);
                imageView.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            } else {
                viewGroup = viewGroup2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS50S0100000_13(this, 265));
        }
    }
}
