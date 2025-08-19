package com.ss.android.ugc.aweme.mid;

import Y.AObserverS81S1200000_13;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.ui.fragment.DetailBottomManagerFragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.mid.JxAppBottomView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mid.JxAppBottomView$bind$1", f = "JxAppBottomView.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class JxAppBottomView$bind$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $schema;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public int label;
    public final /* synthetic */ JxAppBottomView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JxAppBottomView$bind$1(JxAppBottomView jxAppBottomView, String str, VideoItemParams videoItemParams, Continuation<? super JxAppBottomView$bind$1> continuation) {
        super(2, continuation);
        this.this$0 = jxAppBottomView;
        this.$schema = str;
        this.$videoItemParams = videoItemParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JxAppBottomView$bind$1(this.this$0, this.$schema, this.$videoItemParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                JxAppBottomView$bind$1$finalSchema$1 jxAppBottomView$bind$1$finalSchema$1 = new JxAppBottomView$bind$1$finalSchema$1(this.this$0, this.$schema, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, jxAppBottomView$bind$1$finalSchema$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            final String str = (String) obj;
            View viewLJIILJJIL = this.this$0.LJIILJJIL();
            final VideoItemParams videoItemParams = this.$videoItemParams;
            final JxAppBottomView jxAppBottomView = this.this$0;
            TimonTransmit.android_view_View_post(viewLJIILJJIL, new Runnable() { // from class: X.0LdT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String desc;
                    String nickname;
                    DetailBottomManagerFragment detailBottomManagerFragment;
                    C0LMC c0lmcR2;
                    IFeedViewHolder curFeedViewHolder;
                    FeedItemFragmentVM feedVM;
                    DetailBottomManagerFragment detailBottomManagerFragment2;
                    C0LMC c0lmcR22;
                    IFeedViewHolder curFeedViewHolder2;
                    VideoItemParams videoItemParams2;
                    C1025120cfr c1025120cfr;
                    String desc2;
                    String nickname2;
                    String eventType;
                    User author;
                    User author2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("JxAppBottomView.bind: desc=");
                    Aweme aweme = videoItemParams.getAweme();
                    if (aweme != null) {
                        desc = aweme.getDesc();
                    } else {
                        desc = null;
                    }
                    sb.append(desc);
                    sb.append(" author=");
                    Aweme aweme2 = videoItemParams.getAweme();
                    if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
                        nickname = author2.getNickname();
                    } else {
                        nickname = null;
                    }
                    sb.append(nickname);
                    sb.append("  ");
                    StringBuilderCache.release(sb);
                    BulletContainerView bulletContainerView = jxAppBottomView.u;
                    if (bulletContainerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                        bulletContainerView = null;
                    }
                    if (!bulletContainerView.isLoadSuccess()) {
                        JxAppBottomView jxAppBottomView2 = jxAppBottomView;
                        String str2 = str;
                        Aweme aweme3 = videoItemParams.getAweme();
                        jxAppBottomView2.getClass();
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("JxAppBottomView.loadUrl: enter desc=");
                            if (aweme3 == null) {
                                desc2 = null;
                            } else {
                                desc2 = aweme3.getDesc();
                            }
                            sb2.append(desc2);
                            sb2.append(" author=");
                            if (aweme3 == null || (author = aweme3.getAuthor()) == null) {
                                nickname2 = null;
                            } else {
                                nickname2 = author.getNickname();
                            }
                            sb2.append(nickname2);
                            sb2.append(" param?.eventType=");
                            FeedParam feedParam = jxAppBottomView2.o;
                            if (feedParam != null) {
                                eventType = feedParam.getEventType();
                            } else {
                                eventType = null;
                            }
                            sb2.append(eventType);
                            StringBuilderCache.release(sb2);
                            if (aweme3 != null && str2 != null) {
                                Bundle bundle = new Bundle();
                                BulletContainerView bulletContainerView2 = jxAppBottomView2.u;
                                if (bulletContainerView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                                    bulletContainerView2 = null;
                                }
                                Uri uri = Uri.parse(str2);
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                                LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                                Map<String, Object> mapLJJII = jxAppBottomView2.LJJII(aweme3);
                                companion.getClass();
                                contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.LIZ(mapLJJII));
                                bulletContainerView2.loadUri(uri, bundle, contextProviderFactory, jxAppBottomView2.v);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mid.JxAppBottomView", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else {
                        jxAppBottomView.LJJIII(videoItemParams.getAweme(), str);
                    }
                    JxAppBottomView jxAppBottomView3 = jxAppBottomView;
                    VideoItemParams videoItemParams3 = videoItemParams;
                    String str3 = str;
                    Fragment fragment = jxAppBottomView3.f;
                    if ((fragment instanceof DetailBottomManagerFragment) && (detailBottomManagerFragment = (DetailBottomManagerFragment) fragment) != null && (c0lmcR2 = detailBottomManagerFragment.r2()) != null && (curFeedViewHolder = c0lmcR2.getCurFeedViewHolder()) != null && (feedVM = curFeedViewHolder.getFeedVM()) != null) {
                        Fragment fragment2 = jxAppBottomView3.f;
                        if ((fragment2 instanceof DetailBottomManagerFragment) && (detailBottomManagerFragment2 = (DetailBottomManagerFragment) fragment2) != null && (c0lmcR22 = detailBottomManagerFragment2.r2()) != null && (curFeedViewHolder2 = c0lmcR22.getCurFeedViewHolder()) != null && (videoItemParams2 = curFeedViewHolder2.getVideoItemParams()) != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && c1025120cfr.isAdded()) {
                            feedVM.u2.observe(c1025120cfr, new AObserverS81S1200000_13(videoItemParams3, jxAppBottomView3, str3, 0));
                            feedVM.A4.observe(c1025120cfr, new AObserverS81S1200000_13(videoItemParams3, jxAppBottomView3, str3, 1));
                            feedVM.C4.observe(c1025120cfr, new AObserverS81S1200000_13(videoItemParams3, jxAppBottomView3, str3, 2));
                            feedVM.S4.observe(c1025120cfr, new AObserverS81S1200000_13(videoItemParams3, jxAppBottomView3, str3, 3));
                        }
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mid.JxAppBottomView$bind$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }
}
