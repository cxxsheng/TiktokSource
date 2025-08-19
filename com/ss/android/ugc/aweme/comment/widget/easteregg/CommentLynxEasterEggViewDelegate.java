package com.ss.android.ugc.aweme.comment.widget.easteregg;

import X.AbstractViewOnAttachStateChangeListenerC1064560dhT;
import X.C1044620dBJ;
import X.C1046010dDY;
import X.C1050390dKc;
import X.C1057020dVJ;
import X.C1064840dhv;
import X.C1065740djN;
import X.C1065750djO;
import X.C1065760djP;
import X.C1065780djR;
import X.C1065790djS;
import X.C1065800djT;
import X.InterfaceC1057460dW1;
import X.InterfaceC1065840djX;
import X.InterfaceC1065860djZ;
import Y.AObjectS162S0100000_24;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.manager.CommentBubbleManager;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.CommentEffectActionLynxEvent;
import com.ss.android.ugc.aweme.comment.model.CommentEffectEgg;
import com.ss.android.ugc.aweme.comment.model.CommentEffectResizeLynxEvent;
import com.ss.android.ugc.aweme.comment.model.DefaultInputConfig;
import com.ss.android.ugc.aweme.comment.model.VideoEffectResource;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.BulletViewNoTouchWrapper;
import com.ss.android.ugc.aweme.comment.widget.easteregg.CommentLynxEasterEggViewDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentLynxEasterEggViewDelegate extends AbstractViewOnAttachStateChangeListenerC1064560dhT implements InterfaceC1065860djZ, InterfaceC1057460dW1 {
    public final FragmentActivity d;
    public BulletViewNoTouchWrapper e;
    public CommentEffectEgg f;
    public int g;
    public int h;
    public final Lazy i;
    public Fragment j;
    public final Lazy k;
    public InterfaceC1065840djX l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9028m;
    public final C1065780djR n;
    public final C1064840dhv o;
    public final C1065740djN p;
    public final C1065790djS q;
    public final C1065760djP r;
    public final C1065750djO s;

    /* renamed from: t, reason: collision with root package name */
    public final C1065800djT f9029t;

    @Override // X.InterfaceC1065860djZ
    public final int getPriority() {
        return 20;
    }

    @Override // X.InterfaceC1057460dW1
    public final void onHide() {
        ((C1050390dKc) this.i.getValue()).o.setValue(1);
        CommentBubbleManager.LIZJ(this);
    }

    @Override // X.InterfaceC1065860djZ
    public final long LIZ() {
        VideoEffectResource videoEffectResource;
        VideoEffectResource videoEffectResource2;
        CommentEffectEgg commentEffectEgg = this.f;
        String surpriseType = null;
        if (commentEffectEgg != null && (videoEffectResource2 = commentEffectEgg.getVideoEffectResource()) != null) {
            surpriseType = videoEffectResource2.getSurpriseType();
        }
        if (!Intrinsics.areEqual("milestone", surpriseType)) {
            CommentEffectEgg commentEffectEgg2 = this.f;
            if (commentEffectEgg2 != null && (videoEffectResource = commentEffectEgg2.getVideoEffectResource()) != null && videoEffectResource.getImageCommentSurpriseConfig() != null) {
                return 0L;
            }
            return 30000L;
        }
        return 0L;
    }

    @Override // X.InterfaceC1065860djZ
    public final void onDismiss() {
        BulletViewNoTouchWrapper bulletViewNoTouchWrapper = this.e;
        if (bulletViewNoTouchWrapper != null) {
            bulletViewNoTouchWrapper.onEvent(new CommentEffectActionLynxEvent());
        }
        BulletViewNoTouchWrapper bulletViewNoTouchWrapper2 = this.e;
        if (bulletViewNoTouchWrapper2 != null) {
            bulletViewNoTouchWrapper2.setVisibility(8);
        }
        ((C1046010dDY) this.k.getValue()).b.setValue(null);
    }

    @Override // X.InterfaceC1057460dW1
    public final void onRelease() {
        EventCenter.unregisterJsEventSubscriber("onCompletion", this.o);
        EventCenter.unregisterJsEventSubscriber("onStart", this.n);
        EventCenter.unregisterJsEventSubscriber("onPlayError", this.p);
        EventCenter.unregisterJsEventSubscriber("onClick", this.q);
        EventCenter.unregisterJsEventSubscriber("playBackgroundVideo", this.r);
        EventCenter.unregisterJsEventSubscriber("pauseBackgroundVideo", this.s);
        EventCenter.unregisterJsEventSubscriber("onClickButton", this.f9029t);
        this.f9028m = false;
        CommentBubbleManager.LIZJ(this);
    }

    @Override // X.InterfaceC1065860djZ
    public final void onShow() {
        BulletViewNoTouchWrapper bulletViewNoTouchWrapper;
        BulletViewNoTouchWrapper bulletViewNoTouchWrapper2;
        CommentEffectEgg commentEffectEgg = this.f;
        if (commentEffectEgg != null && !TextUtils.isEmpty(commentEffectEgg.getRawData()) && !TextUtils.isEmpty(commentEffectEgg.getSchema())) {
            LJ();
            BulletViewNoTouchWrapper bulletViewNoTouchWrapper3 = this.e;
            if (bulletViewNoTouchWrapper3 != null) {
                if (this.h > 0 && this.g > 0 && ((bulletViewNoTouchWrapper3.getHeight() != this.h || (bulletViewNoTouchWrapper2 = this.e) == null || bulletViewNoTouchWrapper2.getWidth() != this.g) && (bulletViewNoTouchWrapper = this.e) != null)) {
                    C1044620dBJ.LJJJLZIJ(this.g, this.h, bulletViewNoTouchWrapper);
                }
                String rawData = commentEffectEgg.getRawData();
                String str = "";
                if (rawData == null) {
                    rawData = "";
                }
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString(rawData);
                lynxInitDataWrapperFromString.put("comment_width", Integer.valueOf(this.g));
                lynxInitDataWrapperFromString.put("comment_height", Integer.valueOf(this.h));
                contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
                String schema = commentEffectEgg.getSchema();
                if (schema != null) {
                    str = schema;
                }
                BulletViewNoTouchWrapper bulletViewNoTouchWrapper4 = this.e;
                Intrinsics.checkNotNull(bulletViewNoTouchWrapper4);
                bulletViewNoTouchWrapper4.loadUri(BulletUriBuilder.oldToNew(str), null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0djQ
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        CommentLynxEasterEggViewDelegate commentLynxEasterEggViewDelegate = this.a;
                        if (!commentLynxEasterEggViewDelegate.f9028m) {
                            EventCenter.registerJsEventSubscriber("onCompletion", commentLynxEasterEggViewDelegate.o);
                            EventCenter.registerJsEventSubscriber("onStart", commentLynxEasterEggViewDelegate.n);
                            EventCenter.registerJsEventSubscriber("onPlayError", commentLynxEasterEggViewDelegate.p);
                            EventCenter.registerJsEventSubscriber("onClick", commentLynxEasterEggViewDelegate.q);
                            EventCenter.registerJsEventSubscriber("playBackgroundVideo", commentLynxEasterEggViewDelegate.r);
                            EventCenter.registerJsEventSubscriber("pauseBackgroundVideo", commentLynxEasterEggViewDelegate.s);
                            EventCenter.registerJsEventSubscriber("onClickButton", commentLynxEasterEggViewDelegate.f9029t);
                            commentLynxEasterEggViewDelegate.f9028m = true;
                        }
                        this.a.getClass();
                    }
                });
            }
        }
    }

    public final void LJFF(C1057020dVJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC1064560dhT
    public final void LIZJ(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.e = (BulletViewNoTouchWrapper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.b_p_res_0x7f0a12b7);
    }

    @Override // X.InterfaceC1057460dW1
    public final void LIZIZ(int i, int i2) {
        this.g = i;
        this.h = i2;
        BulletViewNoTouchWrapper bulletViewNoTouchWrapper = this.e;
        if (bulletViewNoTouchWrapper != null) {
            bulletViewNoTouchWrapper.onEvent(new CommentEffectResizeLynxEvent(i, i2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0djT] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0djR] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0dhv] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0djN] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0djS] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0djP] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0djO] */
    public CommentLynxEasterEggViewDelegate(ViewStub viewStub, FragmentActivity activity) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.d = activity;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 402));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 403));
        this.k = lazy;
        this.n = new JsEventSubscriber() { // from class: X.0djR
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                VideoCommentPageParam videoCommentPageParamLIZ;
                final String resourceType;
                final int triggerType;
                final String keyWord;
                final Boolean fromSender;
                final Boolean fromReceiver;
                final Integer numValueOf;
                final String surpriseType;
                String milestoneType;
                String cid;
                String str;
                String str2;
                VideoEffectResource videoEffectResource;
                VideoEffectResource videoEffectResource2;
                VideoEffectResource videoEffectResource3;
                int type;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.getClass();
                ((C1046010dDY) this.a.k.getValue()).c.postValue(Boolean.TRUE);
                CommentLynxEasterEggViewDelegate commentLynxEasterEggViewDelegate = this.a;
                InterfaceC1065840djX interfaceC1065840djX = commentLynxEasterEggViewDelegate.l;
                if (interfaceC1065840djX != null && (videoCommentPageParamLIZ = interfaceC1065840djX.LIZ()) != null) {
                    CommentEffectEgg commentEffectEgg = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg != null && (videoEffectResource3 = commentEffectEgg.getVideoEffectResource()) != null && 2 <= (type = videoEffectResource3.getType()) && type < 8) {
                        resourceType = "mention";
                    } else {
                        CommentEffectEgg commentEffectEgg2 = commentLynxEasterEggViewDelegate.f;
                        if (commentEffectEgg2 != null) {
                            resourceType = commentEffectEgg2.getResourceType();
                        } else {
                            resourceType = null;
                        }
                    }
                    final String enterFrom = videoCommentPageParamLIZ.getEnterFrom();
                    final String groupId = videoCommentPageParamLIZ.getGroupId();
                    final String authorUid = videoCommentPageParamLIZ.getAuthorUid();
                    CommentEffectEgg commentEffectEgg3 = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg3 != null) {
                        triggerType = commentEffectEgg3.getTriggerType();
                    } else {
                        triggerType = 1;
                    }
                    CommentEffectEgg commentEffectEgg4 = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg4 != null) {
                        keyWord = commentEffectEgg4.getKeyWord();
                    } else {
                        keyWord = null;
                    }
                    CommentEffectEgg commentEffectEgg5 = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg5 != null) {
                        fromSender = commentEffectEgg5.getFromSender();
                    } else {
                        fromSender = null;
                    }
                    CommentEffectEgg commentEffectEgg6 = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg6 != null) {
                        fromReceiver = commentEffectEgg6.getFromReceiver();
                    } else {
                        fromReceiver = null;
                    }
                    CommentEffectEgg commentEffectEgg7 = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg7 != null && (videoEffectResource2 = commentEffectEgg7.getVideoEffectResource()) != null) {
                        numValueOf = Integer.valueOf(videoEffectResource2.getEffectId());
                    } else {
                        numValueOf = null;
                    }
                    CommentEffectEgg commentEffectEgg8 = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg8 != null && (videoEffectResource = commentEffectEgg8.getVideoEffectResource()) != null) {
                        surpriseType = videoEffectResource.getSurpriseType();
                    } else {
                        surpriseType = null;
                    }
                    CommentEffectEgg commentEffectEgg9 = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg9 != null) {
                        milestoneType = commentEffectEgg9.getMilestoneType();
                    } else {
                        milestoneType = null;
                    }
                    CommentEffectEgg commentEffectEgg10 = commentLynxEasterEggViewDelegate.f;
                    if (commentEffectEgg10 != null) {
                        cid = commentEffectEgg10.getCid();
                    } else {
                        cid = null;
                    }
                    final String str3 = cid;
                    final String str4 = milestoneType;
                    new Object(enterFrom, groupId, authorUid, triggerType, resourceType, keyWord, fromSender, fromReceiver, numValueOf, surpriseType, str4, str3) { // from class: X.0djb
                        public final String LIZ;
                        public final String LIZIZ;
                        public final String LIZJ;
                        public final int LIZLLL;
                        public final String LJ;
                        public final String LJFF;
                        public final Boolean LJI;
                        public final Boolean LJII;
                        public final Integer LJIIIIZZ;
                        public final String LJIIIZ;
                        public final String LJIIJ;
                        public final String LJIIJJI;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C1065880djb)) {
                                return false;
                            }
                            C1065880djb c1065880djb = (C1065880djb) obj;
                            return Intrinsics.areEqual(this.LIZ, c1065880djb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1065880djb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1065880djb.LIZJ) && this.LIZLLL == c1065880djb.LIZLLL && Intrinsics.areEqual(this.LJ, c1065880djb.LJ) && Intrinsics.areEqual(this.LJFF, c1065880djb.LJFF) && Intrinsics.areEqual(this.LJI, c1065880djb.LJI) && Intrinsics.areEqual(this.LJII, c1065880djb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1065880djb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1065880djb.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1065880djb.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1065880djb.LJIIJJI);
                        }

                        public final int hashCode() {
                            String str5 = this.LIZ;
                            int iHashCode = (str5 == null ? 0 : str5.hashCode()) * 31;
                            String str6 = this.LIZIZ;
                            int iHashCode2 = (iHashCode + (str6 == null ? 0 : str6.hashCode())) * 31;
                            String str7 = this.LIZJ;
                            int iHashCode3 = (((iHashCode2 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.LIZLLL) * 31;
                            String str8 = this.LJ;
                            int iHashCode4 = (iHashCode3 + (str8 == null ? 0 : str8.hashCode())) * 31;
                            String str9 = this.LJFF;
                            int iHashCode5 = (iHashCode4 + (str9 == null ? 0 : str9.hashCode())) * 31;
                            Boolean bool = this.LJI;
                            int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
                            Boolean bool2 = this.LJII;
                            int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
                            Integer num = this.LJIIIIZZ;
                            int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
                            String str10 = this.LJIIIZ;
                            int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
                            String str11 = this.LJIIJ;
                            int iHashCode10 = (iHashCode9 + (str11 == null ? 0 : str11.hashCode())) * 31;
                            String str12 = this.LJIIJJI;
                            return iHashCode10 + (str12 != null ? str12.hashCode() : 0);
                        }

                        public final String toString() {
                            return "CommentEasterEggMobParams(enterFrom=" + this.LIZ + ", aid=" + this.LIZIZ + ", authorId=" + this.LIZJ + ", type=" + this.LIZLLL + ", resourceType=" + this.LJ + ", keyword=" + this.LJFF + ", fromSender=" + this.LJI + ", fromReceiver=" + this.LJII + ", effectId=" + this.LJIIIIZZ + ", surpriseType=" + this.LJIIIZ + ", milestoneType=" + this.LJIIJ + ", cid=" + this.LJIIJJI + ')';
                        }

                        {
                            this.LIZ = enterFrom;
                            this.LIZIZ = groupId;
                            this.LIZJ = authorUid;
                            this.LIZLLL = triggerType;
                            this.LJ = resourceType;
                            this.LJFF = keyWord;
                            this.LJI = fromSender;
                            this.LJII = fromReceiver;
                            this.LJIIIIZZ = numValueOf;
                            this.LJIIIZ = surpriseType;
                            this.LJIIJ = str4;
                            this.LJIIJJI = str3;
                        }
                    };
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("group_id", groupId);
                    eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                    boolean zLJJ = C10W6.LJJ(authorUid);
                    String str5 = ProfileManager.VERSION;
                    if (!zLJJ) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_author", str);
                    eventMapBuilderNewBuilder.appendParam("is_post_comment", triggerType);
                    if (resourceType == null) {
                        resourceType = "default";
                    }
                    eventMapBuilderNewBuilder.appendParam("resource_type", resourceType);
                    eventMapBuilderNewBuilder.appendParam("cmt_popup_keyword", keyWord);
                    if (fromSender != null) {
                        if (!fromSender.booleanValue()) {
                            str2 = "0";
                        } else {
                            str2 = ProfileManager.VERSION;
                        }
                        eventMapBuilderNewBuilder.appendParam("is_sender", str2);
                    }
                    if (fromReceiver != null) {
                        if (!fromReceiver.booleanValue()) {
                            str5 = "0";
                        }
                        eventMapBuilderNewBuilder.appendParam("is_receiver", str5);
                    }
                    if (numValueOf != null) {
                        eventMapBuilderNewBuilder.appendParam("caidan_id", numValueOf.intValue());
                    }
                    if (surpriseType != null) {
                        eventMapBuilderNewBuilder.appendParam("surprise_type", surpriseType);
                    }
                    if (milestoneType != null) {
                        eventMapBuilderNewBuilder.appendParam("milestone_type", milestoneType);
                    }
                    eventMapBuilderNewBuilder.appendParam("comment_id", cid);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_comment_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobCommentEasterEgg", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentEasterEggMobParams;)V", ProfileManager.VERSION);
                }
                CommentLynxEasterEggViewDelegate bubbleView = this.a;
                boolean z = CommentBubbleManager.LIZ;
                Intrinsics.checkNotNullParameter(bubbleView, "bubbleView");
                InterfaceC1065850djY interfaceC1065850djY = CommentBubbleManager.LIZLLL.get(bubbleView);
                if (interfaceC1065850djY != null) {
                    interfaceC1065850djY.LIZ();
                }
                final CommentLynxEasterEggViewDelegate commentLynxEasterEggViewDelegate2 = this.a;
                BulletViewNoTouchWrapper bulletViewNoTouchWrapper = commentLynxEasterEggViewDelegate2.e;
                if (bulletViewNoTouchWrapper != null) {
                    TimonTransmit.android_view_View_postDelayed(bulletViewNoTouchWrapper, new Runnable() { // from class: X.0di9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BulletViewNoTouchWrapper bulletViewNoTouchWrapper2 = commentLynxEasterEggViewDelegate2.e;
                            if (bulletViewNoTouchWrapper2 != null) {
                                bulletViewNoTouchWrapper2.setVisibility(0);
                            }
                        }
                    }, 300L);
                }
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                FragmentActivity fragmentActivity = this.a.d;
                AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
                audioCommentPlayStateModel.LJIIJJI();
                audioCommentPlayStateModel.LJIIIZ("jump_other_page");
                commentServiceLLLL.LLJJIJIL(fragmentActivity, audioCommentPlayStateModel);
            }
        };
        this.o = new JsEventSubscriber() { // from class: X.0dhv
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.getClass();
                ((C1046010dDY) this.a.k.getValue()).c.postValue(Boolean.FALSE);
                CommentBubbleManager.LIZ(this.a);
                BulletViewNoTouchWrapper bulletViewNoTouchWrapper = this.a.e;
                if (bulletViewNoTouchWrapper != null) {
                    bulletViewNoTouchWrapper.setVisibility(8);
                }
                C1063530dfo.LJ(this.a.d, new C1063660dg1("comment_list", "jump_other_page"));
            }
        };
        this.p = new JsEventSubscriber() { // from class: X.0djN
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.getClass();
                CommentBubbleManager.LIZ(this.a);
                ((C1050390dKc) this.a.i.getValue()).o.setValue(1);
            }
        };
        this.q = new JsEventSubscriber() { // from class: X.0djS
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                VideoCommentPageParam videoCommentPageParamLIZ;
                int triggerType;
                String surpriseType;
                String jumpUrl;
                Integer numValueOf;
                VideoEffectResource videoEffectResource;
                VideoEffectResource videoEffectResource2;
                VideoEffectResource videoEffectResource3;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                CommentLynxEasterEggViewDelegate commentLynxEasterEggViewDelegate = this.a;
                InterfaceC1065840djX interfaceC1065840djX = commentLynxEasterEggViewDelegate.l;
                if (interfaceC1065840djX != null && (videoCommentPageParamLIZ = interfaceC1065840djX.LIZ()) != null) {
                    CommentEffectEgg commentEffectEgg = commentLynxEasterEggViewDelegate.f;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", videoCommentPageParamLIZ.getEnterFrom());
                    eventMapBuilderNewBuilder.appendParam("group_id", videoCommentPageParamLIZ.getGroupId());
                    eventMapBuilderNewBuilder.appendParam("author_id", videoCommentPageParamLIZ.getAuthorUid());
                    if (commentEffectEgg != null) {
                        triggerType = commentEffectEgg.getTriggerType();
                    } else {
                        triggerType = 1;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_post_comment", triggerType);
                    String keyWord = null;
                    if (commentEffectEgg != null && (videoEffectResource3 = commentEffectEgg.getVideoEffectResource()) != null) {
                        surpriseType = videoEffectResource3.getSurpriseType();
                    } else {
                        surpriseType = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("surprise_type", surpriseType);
                    if (commentEffectEgg != null && (videoEffectResource2 = commentEffectEgg.getVideoEffectResource()) != null) {
                        jumpUrl = videoEffectResource2.getJumpUrl();
                    } else {
                        jumpUrl = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("page_detail", jumpUrl);
                    if (commentEffectEgg != null && (videoEffectResource = commentEffectEgg.getVideoEffectResource()) != null) {
                        numValueOf = Integer.valueOf(videoEffectResource.getEffectId());
                    } else {
                        numValueOf = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("caidan_id", numValueOf);
                    if (commentEffectEgg != null) {
                        keyWord = commentEffectEgg.getKeyWord();
                    }
                    eventMapBuilderNewBuilder.appendParam("cmt_popup_keyword", keyWord);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_comment_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobCommentEasterEggClick", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Lcom/ss/android/ugc/aweme/comment/model/CommentEffectEgg;)V", "0");
                }
            }
        };
        this.r = new JsEventSubscriber() { // from class: X.0djP
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ((C1050390dKc) this.a.i.getValue()).o.setValue(1);
            }
        };
        this.s = new JsEventSubscriber() { // from class: X.0djO
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ((C1050390dKc) this.a.i.getValue()).o.setValue(2);
            }
        };
        this.f9029t = new JsEventSubscriber() { // from class: X.0djT
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String strOptString;
                XReadableMap xReadableMapOptMap;
                VideoCommentPageParam videoCommentPageParamLIZ;
                String enterFrom;
                String groupId;
                String authorUid;
                String cid;
                final InterfaceC1047640dGB interfaceC1047640dGB;
                VideoEffectResource videoEffectResource;
                final DefaultInputConfig defaultInputConfig;
                String strOptString2;
                String strOptString3;
                VideoCommentPageParam videoCommentPageParamLIZ2;
                Integer numValueOf;
                String milestoneType;
                VideoEffectResource videoEffectResource2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                String keyWord = null;
                final VideoCommentPageParam videoCommentPageParamLIZ3 = null;
                if (params != null) {
                    strOptString = XCollectionsKt.optString(params, "actionType", "");
                } else {
                    strOptString = null;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    xReadableMapOptMap = XCollectionsKt.optMap(params2, "methodData", null);
                } else {
                    xReadableMapOptMap = null;
                }
                CommentLynxEasterEggViewDelegate commentLynxEasterEggViewDelegate = this.a;
                InterfaceC1065840djX interfaceC1065840djX = commentLynxEasterEggViewDelegate.l;
                if (interfaceC1065840djX != null && (videoCommentPageParamLIZ2 = interfaceC1065840djX.LIZ()) != null) {
                    CommentEffectEgg commentEffectEgg = commentLynxEasterEggViewDelegate.f;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", videoCommentPageParamLIZ2.getEnterFrom());
                    eventMapBuilderNewBuilder.appendParam("group_id", videoCommentPageParamLIZ2.getGroupId());
                    eventMapBuilderNewBuilder.appendParam("author_id", videoCommentPageParamLIZ2.getAuthorUid());
                    if (commentEffectEgg != null && (videoEffectResource2 = commentEffectEgg.getVideoEffectResource()) != null) {
                        numValueOf = Integer.valueOf(videoEffectResource2.getEffectId());
                    } else {
                        numValueOf = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("caidan_id", numValueOf);
                    eventMapBuilderNewBuilder.appendParam("action_type", strOptString);
                    if (commentEffectEgg != null) {
                        milestoneType = commentEffectEgg.getMilestoneType();
                    } else {
                        milestoneType = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("milestone_type", milestoneType);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("milestone_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobMilestonePopupClick", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Lcom/ss/android/ugc/aweme/comment/model/CommentEffectEgg;Ljava/lang/String;)V", "0");
                }
                if (strOptString != null) {
                    int iHashCode = strOptString.hashCode();
                    String str = ProfileManager.VERSION;
                    if (iHashCode != -1284854860) {
                        if (iHashCode != -1012118775) {
                            if (iHashCode == 2096365912 && strOptString.equals("click_publish")) {
                                if (xReadableMapOptMap != null) {
                                    strOptString2 = XCollectionsKt.optString(xReadableMapOptMap, "publishImageBase64", "");
                                } else {
                                    strOptString2 = null;
                                }
                                try {
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        byte[] bArrDecode = Base64.decode(strOptString2, 0);
                                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                                        strOptString3 = new String(bArrDecode, Charsets.UTF_8);
                                    } else if (xReadableMapOptMap != null) {
                                        strOptString3 = XCollectionsKt.optString(xReadableMapOptMap, "publishImageUrl", "");
                                    } else {
                                        strOptString3 = null;
                                    }
                                    CommentLynxEasterEggViewDelegate commentLynxEasterEggViewDelegate2 = this.a;
                                    final Activity currentActivity = commentLynxEasterEggViewDelegate2.d;
                                    InterfaceC1065840djX interfaceC1065840djX2 = commentLynxEasterEggViewDelegate2.l;
                                    if (interfaceC1065840djX2 != null) {
                                        videoCommentPageParamLIZ3 = interfaceC1065840djX2.LIZ();
                                    }
                                    final CommentEffectEgg commentEffectEgg2 = this.a.f;
                                    if (strOptString3 != null) {
                                        if (currentActivity == null) {
                                            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                        }
                                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strOptString3);
                                        lightenImageRequestBuilderLoad.with(currentActivity);
                                        lightenImageRequestBuilderLoad.download(new AbstractC542220L8f() { // from class: X.0djU
                                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                            public final void onCompleted(File file) {
                                                String path;
                                                if (file != null) {
                                                    path = file.getPath();
                                                } else {
                                                    path = null;
                                                }
                                                final String strValueOf = String.valueOf(path);
                                                final VideoCommentPageParam videoCommentPageParam = videoCommentPageParamLIZ3;
                                                final String string = UUID.randomUUID().toString();
                                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                Hive.INSTANCE.loadServiceByUser(IExternalService.class, "CommentPublishComposerHelper", new Function2<IExternalService, String, Unit>() { // from class: com.ss.android.ugc.aweme.comment.helper.CommentPublishComposerHelper$startEditorFromMilestoneEggToStoryComposer$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService, String str2) {
                                                        IExternalService loadServiceByUser = iExternalService;
                                                        String it = str2;
                                                        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
                                                        Intrinsics.checkNotNullParameter(it, "it");
                                                        IComposerService iComposerServiceComposerService = loadServiceByUser.composerService();
                                                        Activity topActivity = ActivityStack.getTopActivity();
                                                        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                                                        IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, topActivity, CreationDslKt.editor(new ALambdaS22S2000000_12(string, strValueOf, 1)), null, CreationDslKt.bizData(new ALambdaS137S1100000_12(videoCommentPageParam, string, 9)), null, null, null, 112, null);
                                                        return Unit.INSTANCE;
                                                    }
                                                });
                                            }

                                            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                                            public final void onFailed(Throwable th) {
                                                String enterFrom2;
                                                String groupId2;
                                                String authorUid2;
                                                Integer numValueOf2;
                                                VideoEffectResource videoEffectResource3;
                                                DuxToast.showToast(currentActivity, R.string.__res_0x7f110a2c, 0);
                                                VideoCommentPageParam videoCommentPageParam = videoCommentPageParamLIZ3;
                                                CommentEffectEgg commentEffectEgg3 = commentEffectEgg2;
                                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                                String milestoneType2 = null;
                                                if (videoCommentPageParam != null) {
                                                    enterFrom2 = videoCommentPageParam.getEnterFrom();
                                                } else {
                                                    enterFrom2 = null;
                                                }
                                                eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom2);
                                                if (videoCommentPageParam != null) {
                                                    groupId2 = videoCommentPageParam.getGroupId();
                                                } else {
                                                    groupId2 = null;
                                                }
                                                eventMapBuilderNewBuilder2.appendParam("group_id", groupId2);
                                                if (videoCommentPageParam != null) {
                                                    authorUid2 = videoCommentPageParam.getAuthorUid();
                                                } else {
                                                    authorUid2 = null;
                                                }
                                                eventMapBuilderNewBuilder2.appendParam("author_id", authorUid2);
                                                if (commentEffectEgg3 != null && (videoEffectResource3 = commentEffectEgg3.getVideoEffectResource()) != null) {
                                                    numValueOf2 = Integer.valueOf(videoEffectResource3.getEffectId());
                                                } else {
                                                    numValueOf2 = null;
                                                }
                                                eventMapBuilderNewBuilder2.appendParam("caidan_id", numValueOf2);
                                                if (commentEffectEgg3 != null) {
                                                    milestoneType2 = commentEffectEgg3.getMilestoneType();
                                                }
                                                eventMapBuilderNewBuilder2.appendParam("milestone_type", milestoneType2);
                                                TrackerAttributionWrapper.mobClickHelperOnEventV3("milestone_save_failure_toast_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobMilestoneSaveFailureToastShow", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Lcom/ss/android/ugc/aweme/comment/model/CommentEffectEgg;)V", "0");
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                } catch (IllegalArgumentException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.w.ea.CommentLynxEasterEggViewDelegate$clickButtonSubscriber$1", "orec1jse", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                                    CrashlyticsWrapper.catchException(e);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("CommentLynxEasterEggViewDelegate#publishToStorySubscriber: imageUrlInBase64=");
                                    sb.append(strOptString2);
                                    sb.append(" decode error");
                                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                                    return;
                                }
                            }
                            return;
                        }
                        strOptString.equals("click_confirm");
                        return;
                    }
                    if (strOptString.equals("click_publish_image")) {
                        CommentLynxEasterEggViewDelegate commentLynxEasterEggViewDelegate3 = this.a;
                        Fragment fragment = commentLynxEasterEggViewDelegate3.j;
                        if (fragment != null && (interfaceC1047640dGB = (InterfaceC1047640dGB) C1056400dUJ.LIZ(InterfaceC1047640dGB.class, fragment)) != null) {
                            interfaceC1047640dGB.DL0("popup_pic_publish", null);
                            CommentEffectEgg commentEffectEgg3 = commentLynxEasterEggViewDelegate3.f;
                            if (commentEffectEgg3 != null && (videoEffectResource = commentEffectEgg3.getVideoEffectResource()) != null && (defaultInputConfig = videoEffectResource.getDefaultInputConfig()) != null) {
                                MentionService mentionService = MentionService.INSTANCE;
                                String userName = defaultInputConfig.getUserName();
                                if (userName == null) {
                                    userName = "";
                                }
                                mentionService.LIZLLL(userName).timeout(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SummonFriendList>() { // from class: X.0djV
                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e2) {
                                        Intrinsics.checkNotNullParameter(e2, "e");
                                        C1053000dOp.LJI("CommentLynxEasterEggViewDelegate#onClickPublishImage: onError");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                        C1053000dOp.LJI("CommentLynxEasterEggViewDelegate#onClickPublishImage: onSubscribe");
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
                                    @Override // io.reactivex.Observer
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void onNext(com.ss.android.ugc.aweme.friends.model.SummonFriendList r7) {
                                        /*
                                            r6 = this;
                                            com.ss.android.ugc.aweme.friends.model.SummonFriendList r7 = (com.ss.android.ugc.aweme.friends.model.SummonFriendList) r7
                                            java.lang.String r0 = "t"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                            java.util.List r0 = r7.getItems()
                                            r3 = 0
                                            if (r0 == 0) goto L72
                                            com.ss.android.ugc.aweme.comment.model.DefaultInputConfig r5 = r2
                                            java.util.Iterator r4 = r0.iterator()
                                        L14:
                                            boolean r0 = r4.hasNext()
                                            if (r0 == 0) goto L70
                                            java.lang.Object r2 = r4.next()
                                            r0 = r2
                                            com.ss.android.ugc.aweme.friends.model.SummonFriendItem r0 = (com.ss.android.ugc.aweme.friends.model.SummonFriendItem) r0
                                            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getUser()
                                            if (r0 == 0) goto L6e
                                            java.lang.String r1 = r0.getUid()
                                        L2b:
                                            java.lang.String r0 = r5.getUserId()
                                            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.LIZIZ(r1, r0)
                                            if (r0 == 0) goto L14
                                        L35:
                                            com.ss.android.ugc.aweme.friends.model.SummonFriendItem r2 = (com.ss.android.ugc.aweme.friends.model.SummonFriendItem) r2
                                            if (r2 == 0) goto L72
                                            com.ss.android.ugc.aweme.profile.model.User r2 = r2.getUser()
                                        L3d:
                                            X.0dGB r0 = r1
                                            r0.setUser(r2)
                                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                            java.lang.String r0 = "CommentLynxEasterEggViewDelegate#onClickPublishImage: onNext, uid="
                                            r1.append(r0)
                                            if (r2 == 0) goto L6c
                                            java.lang.String r0 = r2.getUid()
                                        L51:
                                            r1.append(r0)
                                            java.lang.String r0 = ", userId="
                                            r1.append(r0)
                                            com.ss.android.ugc.aweme.comment.model.DefaultInputConfig r0 = r2
                                            if (r0 == 0) goto L61
                                            java.lang.String r3 = r0.getUserId()
                                        L61:
                                            r1.append(r3)
                                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                            X.C1053000dOp.LJI(r0)
                                            return
                                        L6c:
                                            r0 = r3
                                            goto L51
                                        L6e:
                                            r1 = r3
                                            goto L2b
                                        L70:
                                            r2 = r3
                                            goto L35
                                        L72:
                                            r2 = r3
                                            goto L3d
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C1065820djV.onNext(java.lang.Object):void");
                                    }
                                });
                            }
                        }
                        InterfaceC1065840djX interfaceC1065840djX3 = this.a.l;
                        if (interfaceC1065840djX3 != null) {
                            videoCommentPageParamLIZ = interfaceC1065840djX3.LIZ();
                        } else {
                            videoCommentPageParamLIZ = null;
                        }
                        CommentEffectEgg commentEffectEgg4 = this.a.f;
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        if (videoCommentPageParamLIZ != null) {
                            enterFrom = videoCommentPageParamLIZ.getEnterFrom();
                        } else {
                            enterFrom = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom);
                        if (videoCommentPageParamLIZ != null) {
                            groupId = videoCommentPageParamLIZ.getGroupId();
                        } else {
                            groupId = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("group_id", groupId);
                        if (videoCommentPageParamLIZ != null) {
                            authorUid = videoCommentPageParamLIZ.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        if (!C10W6.LJJ(authorUid)) {
                            str = "0";
                        }
                        eventMapBuilderNewBuilder2.appendParam("is_author", str);
                        if (commentEffectEgg4 != null) {
                            cid = commentEffectEgg4.getCid();
                        } else {
                            cid = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("comment_id", cid);
                        if (commentEffectEgg4 != null) {
                            keyWord = commentEffectEgg4.getKeyWord();
                        }
                        eventMapBuilderNewBuilder2.appendParam("cmt_popup_keyword", keyWord);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_popup_publish_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobCommentEasterEggClickPublishImage", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Lcom/ss/android/ugc/aweme/comment/model/CommentEffectEgg;)V", "0");
                    }
                }
            }
        };
        ((C1046010dDY) lazy.getValue()).b.observe(activity, new AObjectS162S0100000_24(this, 54));
    }
}
