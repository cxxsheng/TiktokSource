package com.ss.android.ugc.aweme.im.sdk.relations.viewholder;

import X.AbstractC1859050yMu;
import X.C0B7U;
import X.C0FF8;
import X.C1720520ulT;
import X.C1736950vBy;
import X.C1754270vdu;
import X.C1848000y55;
import X.C1849320y7D;
import X.C1849950y8E;
import X.C1850040y8N;
import X.C1850260y8j;
import X.C1850490y96;
import X.C1850630y9K;
import X.C1850840y9f;
import X.C1850920y9n;
import X.C1851580yAr;
import X.C1851590yAs;
import X.C1853250yDY;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C555440Ljf;
import X.C568800MCl;
import X.C579310Mh4;
import X.C879350YUw;
import X.InterfaceC1849940y8D;
import X.InterfaceC1851510yAk;
import X.InterfaceC559030LpS;
import Y.ACallableS0S1211000_36;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMFixFetchUserANRSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMTopOnlineAvatarResizeSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSkylightSubtitleSettings;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.DotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarGuest;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.UserVirtualAnimAvatarStruct;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

@Deprecated(message = "重构实验SkylightViewHolder需要同步")
/* loaded from: classes31.dex */
public class BaseUserViewHolder extends C1850630y9K {
    public static HashMap<String, Pair<Boolean, String>> E;
    public boolean A;
    public final View B;
    public Object C;
    public final C1850260y8j D;
    public final Lazy c;
    public final AvatarImageView d;
    public final AppCompatTextView e;
    public final FrameLayout f;
    public final ImageView g;
    public final RemoteImageView h;
    public final RemoteImageView i;
    public final RemoteImageView j;
    public final AppCompatTextView k;
    public final FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final RemoteImageView f10836m;
    public final View n;
    public final RemoteImageView o;
    public final View p;
    public final View q;
    public final FrameLayout r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public RecommendFriendsInfo f10837t;
    public IMBaseSession u;
    public C0B7U v;
    public final Lazy w;
    public final C1850490y96 x;
    public C1849950y8E<?> y;
    public Object z;

    public void A2(IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
    }

    public void C2(AbstractC1859050yMu session) {
        Intrinsics.checkNotNullParameter(session, "session");
    }

    public void D2(Integer num) {
    }

    public String o2(Boolean bool) {
        return "recommend";
    }

    public String t2() {
        return null;
    }

    public InterfaceC1849940y8D p2() {
        return this.D;
    }

    public Integer q2() {
        return -1;
    }

    public View.OnLongClickListener x2() {
        return new View.OnLongClickListener() { // from class: X.0y94
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1850470y94.class.getName());
                return LIZ(this, view);
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
            public static boolean LIZ(ViewOnLongClickListenerC1850470y94 viewOnLongClickListenerC1850470y94, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1850470y94.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.vie.BaseUserViewHolder$obtainLongClickListener$1", "com_ss_android_ugc_aweme_im_sdk_relations_viewholder_BaseUserViewHolder$obtainLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                RecommendFriendsInfo recommendFriendsInfo = viewOnLongClickListenerC1850470y94.a.f10837t;
                boolean z = false;
                if (recommendFriendsInfo == null) {
                    IMLog.LIZIZ("TopOnline-BaseUserViewHolder", "obtainLongClickListener, info is null ");
                } else if (recommendFriendsInfo.LJI() == 1 && (view.getContext() instanceof Activity)) {
                    ?? BooleanValue = viewOnLongClickListenerC1850470y94.a.m2(recommendFriendsInfo).getFirst().booleanValue();
                    C1850490y96 c1850490y96 = viewOnLongClickListenerC1850470y94.a.x;
                    if (c1850490y96 != null) {
                        Intrinsics.checkNotNull(view);
                        BaseUserViewHolder baseUserViewHolder = viewOnLongClickListenerC1850470y94.a;
                        if (BooleanValue > 0) {
                            z = true;
                        }
                        c1850490y96.LIZJ(view, baseUserViewHolder.o2(Boolean.valueOf(z)));
                    }
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // X.C1850630y9K
    public void n() {
        EventBusWrapper.register(this);
        C1850490y96 c1850490y96 = this.x;
        if (c1850490y96 != null) {
            c1850490y96.LIZJ = true;
        }
    }

    public String s2() {
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo != null) {
            return C1850920y9n.LIZJ(recommendFriendsInfo);
        }
        return "";
    }

    @Override // X.C1850630y9K
    public void detachView() {
        EventBusWrapper.unregister(this);
        C1849950y8E<?> c1849950y8E = this.y;
        if (c1849950y8E != null) {
            c1849950y8E.LIZJ();
        }
        C1850490y96 c1850490y96 = this.x;
        if (c1850490y96 != null) {
            c1850490y96.LIZJ = false;
            c1850490y96.LIZLLL();
        }
    }

    public final int r2() {
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo == null) {
            return -1;
        }
        if (m2(recommendFriendsInfo).getFirst().booleanValue()) {
            return 1;
        }
        if (!UserActiveStatusManager.LJIJJ()) {
            return -1;
        }
        return 0;
    }

    public void u2() {
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        Intrinsics.checkNotNull(recommendFriendsInfo);
        Pair<Boolean, String> pairM2 = m2(recommendFriendsInfo);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("awe_type", o2(pairM2.getFirst()));
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJIL(getAdapterPosition() + 1, "index");
        c1849320y7D.LJI(q2(), "online_dot");
        c1849320y7D.LJJIFFI("click_type", "cell");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(this.f10837t));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
    }

    public boolean k2() {
        String strLJIIL;
        VirtualAvatarGuest virtualAvatarGuestLJIJ;
        UserVirtualCharacterStruct userVirtualCharacterStructLIZ;
        UrlModel urlModel;
        UrlModel urlModel2;
        Object tag;
        UrlModel urlModel3;
        String uri;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getProfile().LIZ()) {
            return false;
        }
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        String urlKey = null;
        if (recommendFriendsInfo != null) {
            strLJIIL = recommendFriendsInfo.LJIIL();
        } else {
            strLJIIL = null;
        }
        if (Intrinsics.areEqual(strLJIIL, C568800MCl.LIZJ())) {
            if (!C1848000y55.LIZ) {
                return false;
            }
        } else {
            boolean z = C1848000y55.LIZ;
            if (!platformAbility.getProfile().LIZ()) {
                return false;
            }
        }
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        if (recommendFriendsInfo2 != null && (virtualAvatarGuestLJIJ = recommendFriendsInfo2.LJIJ()) != null && (userVirtualCharacterStructLIZ = virtualAvatarGuestLJIJ.LIZ()) != null) {
            RemoteImageView remoteImageView = this.o;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            AvatarImageView avatarImageView = this.d;
            if (avatarImageView != null) {
                avatarImageView.setVisibility(8);
            }
            UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct = userVirtualCharacterStructLIZ.virtualAnimAvatar;
            if (userVirtualAnimAvatarStruct != null) {
                urlModel = userVirtualAnimAvatarStruct.largeVirtualAvatar;
            } else {
                urlModel = null;
            }
            if (urlModel != null) {
                if (userVirtualAnimAvatarStruct != null && (urlModel2 = userVirtualAnimAvatarStruct.largeVirtualAvatar) != null) {
                    if (0 == 0) {
                        RemoteImageView remoteImageView2 = this.o;
                        if (remoteImageView2 != null) {
                            tag = remoteImageView2.getTag(67108864);
                        } else {
                            tag = null;
                        }
                        if (tag instanceof UrlModel) {
                            urlModel3 = (UrlModel) tag;
                        } else {
                            urlModel3 = null;
                        }
                        String uri2 = urlModel2.getUri();
                        if (urlModel3 != null) {
                            uri = urlModel3.getUri();
                        } else {
                            uri = null;
                        }
                        if (Intrinsics.areEqual(uri2, uri)) {
                            String urlKey2 = urlModel2.getUrlKey();
                            if (urlModel3 != null) {
                                urlKey = urlModel3.getUrlKey();
                            }
                            if (Intrinsics.areEqual(urlKey2, urlKey)) {
                                return true;
                            }
                        }
                        RemoteImageView remoteImageView3 = this.o;
                        if (remoteImageView3 != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView3);
                            c555440Ljf.LIZ("cause_BaseUserViewHolder1");
                            c555440Ljf.LIZ.setUrlModel(urlModel2);
                            c555440Ljf.LIZ.setAutoPlayAnimations(true);
                            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                            c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                            c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_legacy_profile_loading);
                            c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_legacy_profile_loading);
                            c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0ylU
                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                                    if (animatable != null) {
                                        try {
                                            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                            animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                                            ((AnimatedDrawable2) animatable).start();
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.vie.BaseUserViewHolder$bindVirtualAvatar$1$1", "onFinalImageSet", "java/lang/Throwable", ProfileManager.VERSION);
                                            IMLog.LIZLLL("bindCloneXAnimAvatar", "onFinalImageSet error ", th);
                                        }
                                    }
                                }
                            });
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                            remoteImageView3.setTag(67108864, urlModel2);
                            return true;
                        }
                    }
                }
                RemoteImageView remoteImageView4 = this.o;
                if (remoteImageView4 != null) {
                    remoteImageView4.setVisibility(8);
                }
                AvatarImageView avatarImageView2 = this.d;
                if (avatarImageView2 != null) {
                    avatarImageView2.setVisibility(0);
                }
                return false;
            }
            urlModel2 = userVirtualCharacterStructLIZ.virtualAvatar;
            if (urlModel2 == null) {
                RemoteImageView remoteImageView5 = this.o;
                if (remoteImageView5 != null) {
                    remoteImageView5.setVisibility(8);
                }
                AvatarImageView avatarImageView3 = this.d;
                if (avatarImageView3 != null) {
                    avatarImageView3.setVisibility(0);
                    return false;
                }
            }
            ImFrescoHelper.LIZ(this.d, urlModel2, "ImFrescoHelper.bindAvatar1");
            RemoteImageView remoteImageView6 = this.o;
            if (remoteImageView6 != null) {
                remoteImageView6.setVisibility(8);
            }
            AvatarImageView avatarImageView4 = this.d;
            if (avatarImageView4 != null) {
                avatarImageView4.setVisibility(0);
            }
            return true;
        }
        return false;
    }

    public final boolean l2(RecommendFriendsInfo recommendFriendsInfo) {
        if (recommendFriendsInfo != null && !recommendFriendsInfo.f10812t) {
            return true;
        }
        return false;
    }

    public Pair<Boolean, String> m2(RecommendFriendsInfo info) {
        long jLongValue;
        boolean online;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LJIJJLI()) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            info.LJJIIJZLJL(UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SESSION_HEARTBEAT, info.LJII()));
            GroupActiveInfo groupActiveInfoLJIIIZ = info.LJIIIZ();
            if (groupActiveInfoLJIIIZ != null) {
                online = groupActiveInfoLJIIIZ.getOnline();
            } else {
                online = false;
            }
            return new Pair<>(Boolean.valueOf(online), null);
        }
        UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
        String strLJIIL = info.LJIIL();
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
        if (lLJIIJ != null) {
            jLongValue = lLJIIJ.longValue();
        } else {
            jLongValue = 0;
        }
        info.LJJII(jLongValue);
        return UserActiveStatusManager.LJJII(info.LJ());
    }

    @Subscribe
    public final void onUserUpdate(C1853250yDY event) {
        String strLJIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(this.s, event.LIZ)) {
            RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
            if (recommendFriendsInfo != null) {
                strLJIIL = recommendFriendsInfo.LJIIL();
            } else {
                strLJIIL = null;
            }
            if (!TextUtils.equals(strLJIIL, event.LIZIZ)) {
                return;
            }
        }
        C0FF8 c0ff8 = new C0FF8();
        String str = event.LIZ;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = event.LIZIZ;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "BaseUserViewHolder";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS920S0100000_36(this, 404));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseUserViewHolder(View itemView) {
        GenericDraweeHierarchy genericDraweeHierarchy;
        RoundingParams roundingParams;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(671));
        ImSkylightSubtitleSettings.LIZ("user_default");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 729));
        this.w = lazy;
        this.d = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed);
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4m8_res_0x7f0ac6bb);
        this.e = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.user_name);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.beh);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        this.g = imageView;
        this.i = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlj);
        this.j = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nln);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mxo);
        this.h = remoteImageView;
        this.k = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_description);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l90);
        this.o = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4u9_res_0x7f0ac800);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5q);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5p);
        RemoteImageView remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnj);
        this.f10836m = remoteImageView2;
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnl);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnk);
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnn);
        this.r = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yiq);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yio);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new DebounceOnClickListener() { // from class: X.0y9D
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.u2();
                if (view != null) {
                    this.a.z2(view);
                }
            }
        });
        C1850490y96 c1850490y96 = new C1850490y96();
        c1850490y96.LIZIZ = itemView;
        this.x = c1850490y96;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, (View.OnLongClickListener) lazy.getValue());
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(remoteImageView2);
        C1720520ulT.LIZJ(imageView);
        C1720520ulT.LJ(4.0f, imageView);
        C1720520ulT.LIZJ(remoteImageView);
        if (C1720520ulT.LIZJ) {
            int i = C1720520ulT.LIZLLL;
            if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null && (roundingParams = genericDraweeHierarchy.getRoundingParams()) != null) {
                roundingParams.setOverlayColor(i);
            }
        }
        this.D = new C1850260y8j(this);
    }

    public void F2(Integer num) {
        Map<String, DotInfo> mapLJJLIIJ;
        DotInfo dotInfo;
        String strLJ;
        String strLIZJ;
        String strLJ2;
        if (t2() == null) {
            return;
        }
        TopOnlineLogic.Companion.getClass();
        RecommendUserResponse recommendUserResponse = TopOnlineLogic.recommendUserResponse;
        if (recommendUserResponse != null && (mapLJJLIIJ = recommendUserResponse.LJJLIIJ()) != null && (dotInfo = mapLJJLIIJ.get(t2())) != null) {
            int iLIZLLL = dotInfo.LIZLLL();
            if (iLIZLLL != 0) {
                if (iLIZLLL == 1) {
                    if (C1865790yXm.LJIILJJIL() && dotInfo.LIZIZ() != null) {
                        strLJ2 = dotInfo.LIZIZ();
                    } else {
                        strLJ2 = dotInfo.LJ();
                    }
                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.j);
                    frescoLoadParams.LIZLLL = strLJ2;
                    frescoLoadParams.setCallerId("interactive_vh");
                    frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                    RemoteImageView remoteImageView = this.j;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    RemoteImageView remoteImageView2 = this.i;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(8);
                    }
                }
            } else {
                if (dotInfo.LIZJ() != null) {
                    if (C1865790yXm.LJIILJJIL() && dotInfo.LIZ() != null) {
                        strLIZJ = dotInfo.LIZ();
                    } else {
                        strLIZJ = dotInfo.LIZJ();
                    }
                    RemoteImageView remoteImageView3 = this.i;
                    if (remoteImageView3 != null) {
                        remoteImageView3.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_bg_session_list_user_avatar_icon));
                    }
                    RemoteImageView remoteImageView4 = this.i;
                    if (remoteImageView4 != null) {
                        Context context = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        int iLJ = ZoomUtils.LJ(context, 4.0d);
                        Context context2 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        int iLJ2 = ZoomUtils.LJ(context2, 4.0d);
                        Context context3 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        int iLJ3 = ZoomUtils.LJ(context3, 4.0d);
                        Context context4 = this.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        remoteImageView4.setPadding(iLJ, iLJ2, iLJ3, ZoomUtils.LJ(context4, 4.0d));
                    }
                    RemoteImageView remoteImageView5 = this.i;
                    if (remoteImageView5 != null) {
                        Intrinsics.checkNotNullExpressionValue(this.itemView.getContext(), "getContext(...)");
                        remoteImageView5.setImageDrawable(new C879350YUw(ZoomUtils.LJ(r2, 10.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ)));
                    }
                } else if (dotInfo.LJ() != null) {
                    if (C1865790yXm.LJIILJJIL() && dotInfo.LIZIZ() != null) {
                        strLJ = dotInfo.LIZIZ();
                    } else {
                        strLJ = dotInfo.LJ();
                    }
                    FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(this.i);
                    frescoLoadParams2.LIZLLL = strLJ;
                    frescoLoadParams2.setCallerId("interactive_vh");
                    frescoLoadParams2.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                    ImFrescoHelper.loadFresco(frescoLoadParams2);
                } else {
                    D2(num);
                    return;
                }
                RemoteImageView remoteImageView6 = this.i;
                if (remoteImageView6 != null) {
                    remoteImageView6.setVisibility(0);
                }
                RemoteImageView remoteImageView7 = this.j;
                if (remoteImageView7 != null) {
                    remoteImageView7.setVisibility(8);
                }
            }
            ImageView imageView = this.g;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        D2(num);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        if (r2.LIZJ().LJIIIZ(r3) != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z2(android.view.View r85) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder.z2(android.view.View):void");
    }

    public void j2(RecommendFriendsInfo info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        C1849950y8E<?> c1849950y8ELIZ = C1850040y8N.LIZ(info, Integer.valueOf(i), this.y);
        if (c1849950y8ELIZ != null) {
            c1849950y8ELIZ.LIZ(p2());
        } else {
            c1849950y8ELIZ = null;
        }
        this.y = c1849950y8ELIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i2(BaseInfo baseInfo, int i) {
        LifecycleOwner lifecycleOwner;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("info: ");
        sb.append(baseInfo);
        IMLog.i("TopOnline-BaseUserViewHolder", StringBuilderCache.release(sb));
        User userLIZLLL = null;
        String name = null;
        userLIZLLL = null;
        if (!(baseInfo instanceof RecommendFriendsInfo)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("info is ");
            if (baseInfo != null) {
                name = baseInfo.getClass().getName();
            }
            sb2.append(name);
            IMLog.i(StringBuilderCache.release(sb2));
            return;
        }
        RecommendFriendsInfo recommendFriendsInfo = (RecommendFriendsInfo) baseInfo;
        j2(recommendFriendsInfo, i);
        this.f10837t = recommendFriendsInfo;
        Intrinsics.checkNotNull(recommendFriendsInfo);
        if (recommendFriendsInfo.f10812t) {
            IMLog.i("TopOnline-BaseUserViewHolder", "isFake");
            AvatarImageView avatarImageView = this.d;
            if (avatarImageView != null) {
                avatarImageView.setImageResource(R.drawable.im_bg_im_online_list_cell_header);
            }
            AppCompatTextView appCompatTextView = this.e;
            if (appCompatTextView != null) {
                appCompatTextView.setText("");
            }
            AppCompatTextView appCompatTextView2 = this.e;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setBackgroundResource(R.drawable.im_bg_im_online_list_cell_name);
                return;
            }
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getMoment().LJJZ(this.itemView, baseInfo);
        InterfaceC1851510yAk moment = platformAbility.getMoment();
        Object obj = this.C;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if (activityLIZ instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) activityLIZ;
        } else {
            lifecycleOwner = null;
        }
        this.C = moment.LJJJ(obj, lifecycleOwner, this.B, new ALambdaS867S0100000_36(this, 728));
        C0FF8 c0ff8 = new C0FF8();
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        Intrinsics.checkNotNull(recommendFriendsInfo2);
        c0ff8.LIZ.LIZIZ = recommendFriendsInfo2.LJIIL();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "TopRecommendOnlineUserListViewHolder-bind";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS920S0100000_36(this, 403));
        C1851590yAs.LIZLLL(this.s);
        if (!k2()) {
            RemoteImageView remoteImageView = this.o;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(8);
            }
            AvatarImageView avatarImageView2 = this.d;
            if (avatarImageView2 != null) {
                avatarImageView2.setVisibility(0);
            }
            if (!TextUtils.isEmpty(recommendFriendsInfo.LJIIZILJ())) {
                ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
                AvatarImageView avatarImageView3 = this.d;
                imFrescoHelper.getClass();
                C555440Ljf c555440LjfLJIJI = ImFrescoHelper.LJIJI(avatarImageView3);
                c555440LjfLJIJI.LIZ("cause_BaseUserViewHolder");
                c555440LjfLJIJI.LIZ.LIZLLL = recommendFriendsInfo.LJIIZILJ();
                c555440LjfLJIJI.LIZ.LJIIZILJ = ((Boolean) ABIMTopOnlineAvatarResizeSettings.LIZ.getValue()).booleanValue();
                ImFrescoHelper.loadFresco(c555440LjfLJIJI.LIZ);
                AvatarImageView avatarImageView4 = this.d;
                boolean zLJIJJLI = recommendFriendsInfo.LJIJJLI();
                if (avatarImageView4 != null && (hierarchy2 = avatarImageView4.getHierarchy()) != null) {
                    RoundingParams roundingParams = new RoundingParams();
                    roundingParams.setRoundAsCircle(true ^ zLJIJJLI);
                    hierarchy2.setRoundingParams(roundingParams);
                }
                AvatarImageView avatarImageView5 = this.d;
                if (avatarImageView5 != null) {
                    avatarImageView5.setBackgroundDrawable(null);
                }
            } else if (recommendFriendsInfo.LJI() == 2) {
                AvatarImageView avatarImageView6 = this.d;
                if (avatarImageView6 != null && (hierarchy = avatarImageView6.getHierarchy()) != null) {
                    RoundingParams roundingParams2 = new RoundingParams();
                    roundingParams2.setRoundAsCircle(true);
                    hierarchy.setRoundingParams(roundingParams2);
                }
                IMLog.i("TopOnline-BaseUserViewHolder", "default avatar for group");
            }
        }
        String strS2 = s2();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("name: ");
        sb3.append(strS2);
        IMLog.i("TopOnline-BaseUserViewHolder", StringBuilderCache.release(sb3));
        AppCompatTextView appCompatTextView3 = this.e;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(strS2);
        }
        AppCompatTextView appCompatTextView4 = this.e;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setBackgroundDrawable(null);
        }
        F2(0);
        C1850490y96 c1850490y96 = this.x;
        if (c1850490y96 != null) {
            c1850490y96.LIZ(recommendFriendsInfo);
        }
        InterfaceC1851510yAk moment2 = platformAbility.getMoment();
        Object obj2 = this.z;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rie);
        String strLJIILLIIL = recommendFriendsInfo.LJIILLIIL(false);
        if (IMFixFetchUserANRSetting.LIZ()) {
            IMUser iMUserLJIIJJI = recommendFriendsInfo.LJIIJJI("BaseUserViewHolder-bind");
            if (iMUserLJIIJJI != null) {
                IMUser.Companion.getClass();
                userLIZLLL = IMUser.Companion.LIZLLL(iMUserLJIIJJI);
            }
        } else {
            IMUser iMUserLJIIJ = recommendFriendsInfo.LJIIJ("BaseUserViewHolder-bind");
            if (iMUserLJIIJ != null) {
                IMUser.Companion.getClass();
                userLIZLLL = IMUser.Companion.LIZLLL(iMUserLJIIJ);
            }
        }
        this.z = moment2.LJJLIL(obj2, context2, viewStub, strLJIILLIIL, userLIZLLL, recommendFriendsInfo.LJIIZILJ(), this.d, this.o, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u5p), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u5q), new ALambdaS867S0100000_36(this, 727));
        this.a = baseInfo;
    }

    public final void w2(Pair<Boolean, String> activeStatusPair, Pair<Boolean, String> pair, Integer num) {
        String strLJIIL;
        HashMap<String, Pair<Boolean, String>> map;
        Intrinsics.checkNotNullParameter(activeStatusPair, "activeStatusPair");
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo != null && (strLJIIL = recommendFriendsInfo.LJIIL()) != null && (map = E) != null) {
            map.put(strLJIIL, activeStatusPair);
        }
        boolean z = !TextUtils.isEmpty(activeStatusPair.getSecond());
        String second = activeStatusPair.getSecond();
        if (second == null) {
            second = "";
        }
        if (this.f10837t != null) {
            if (pair != null && pair.getFirst().booleanValue() == activeStatusPair.getFirst().booleanValue() && TextUtils.isEmpty(pair.getSecond()) == TextUtils.isEmpty(activeStatusPair.getSecond())) {
                return;
            }
            boolean zBooleanValue = activeStatusPair.getFirst().booleanValue();
            if (num != null && num.intValue() == 0) {
                ImTask.callInBackground("BaseUserViewHolder_logShow", new ACallableS0S1211000_36(zBooleanValue ? 1 : 0, second, this, num, z, 1));
            } else {
                v2(zBooleanValue ? 1 : 0, second, this.s, num, z);
            }
        }
    }

    public void v2(int i, String text, String str, Integer num, boolean z) {
        boolean z2;
        String str2;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strO2 = o2(Boolean.valueOf(z2));
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(i, "online_dot");
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo == null || (str2 = recommendFriendsInfo.v) == null) {
            str2 = "";
        }
        c1849320y7D.LJJIFFI("request_id", str2);
        if (!((Boolean) this.c.getValue()).booleanValue()) {
            text = "";
        }
        c1849320y7D.LJJIFFI("online_status", text);
        if (str == null) {
            str = "";
        }
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJJIFFI("awe_type", strO2);
        c1849320y7D.LJIL(getAdapterPosition() + 1, "index");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(this.f10837t));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF("online_board_cell_show", c1849320y7D.builder());
    }
}
