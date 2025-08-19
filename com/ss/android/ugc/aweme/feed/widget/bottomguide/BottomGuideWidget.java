package com.ss.android.ugc.aweme.feed.widget.bottomguide;

import X.AbstractC915740ZpR;
import X.AbstractC916820ZrB;
import X.C1EWD;
import X.C915730ZpQ;
import X.C916540Zqj;
import X.C916590Zqo;
import X.C920120ZwV;
import X.InterfaceC916870ZrG;
import Y.ACListenerS35S0200000_22;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewPromotion;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.base.BottomWidgetPriority;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.LiveHalfImageView;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BottomGuideWidget extends AbstractC916820ZrB {
    public static int B;
    public static final Lazy<C916590Zqo> C = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(860));

    /* renamed from: t, reason: collision with root package name */
    public boolean f10177t;
    public Disposable u;
    public AbstractC915740ZpR v;
    public Aweme w;
    public Room x;
    public PreviewPromotion y;
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(861));
    public final int A = ((C916540Zqj.LIZIZ().LJFF * 24) * 3600) * 1000;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "BottomGuideWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o_w_res_0x7f0a6592;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return BottomWidgetPriority.BOTTOM_GUIDE_WIDGET;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJI;
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        clear();
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final AbstractC915740ZpR Ai() {
        final Context context = this.context;
        if (context == null) {
            return null;
        }
        if (Ci(null)) {
            return new C915730ZpQ(context);
        }
        int i = C916540Zqj.LIZIZ().LIZJ;
        if (i == 1) {
            return new AbstractC915740ZpR(context) { // from class: X.0ZpN
                public final TextView f;
                public final View g;
                public final ViewGroup h;
                public InterfaceC915710ZpO i;

                @Override // X.AbstractC915740ZpR
                public final void LIZIZ() {
                    ViewGroup viewGroup = this.h;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    InterfaceC915710ZpO interfaceC915710ZpO = this.i;
                    if (interfaceC915710ZpO != null) {
                        interfaceC915710ZpO.stop();
                    }
                    this.i = null;
                }

                @Override // X.AbstractC915740ZpR, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bottomguide.v.CommentBottomGuideView", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_CommentBottomGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    TextView textView;
                    ViewGroup viewGroup;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21f2, this, true);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b8c);
                    } else {
                        textView = null;
                    }
                    this.f = textView;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b8e);
                    } else {
                        viewGroup = null;
                    }
                    this.h = viewGroup;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b8f);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    Lazy lazy = ServiceCache.LIZ;
                    ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                    this.i = liveService != null ? liveService.getFakeDiggView(context) : null;
                    setClipChildren(false);
                }

                @Override // X.AbstractC915740ZpR
                public final void LIZ(VHPreviewContext vHPreviewContext, Aweme aweme) {
                    View view;
                    RoomAuthStatus roomAuthStatus;
                    RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle;
                    RoomAuthStatus.Style style;
                    RoomAuthStatus roomAuthStatus2;
                    super.LIZ(vHPreviewContext, aweme);
                    Room mRoom = getMRoom();
                    if (mRoom != null && (roomAuthStatus2 = mRoom.mRoomAuthStatus) != null && !roomAuthStatus2.enableDigg) {
                        View view2 = this.g;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        ViewGroup viewGroup = this.h;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                    } else {
                        View view3 = this.g;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                        View view4 = this.g;
                        if (view4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS59S0100000_22(this, 49));
                        }
                        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 5, 7});
                        Room mRoom2 = getMRoom();
                        Integer numValueOf = null;
                        if (mRoom2 != null && (roomAuthStatus = mRoom2.mRoomAuthStatus) != null && (roomAuthSpecialStyle = roomAuthStatus.roomAuthSpecialStyle) != null && (style = roomAuthSpecialStyle.likeStyle) != null) {
                            numValueOf = Integer.valueOf(style.unableStyle);
                        }
                        if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf)) {
                            Lazy lazy = ServiceCache.LIZ;
                            ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                            if (liveService != null && Intrinsics.areEqual(liveService.getDiggScoreDegrade(), Boolean.FALSE)) {
                                Object obj = this.i;
                                if ((obj instanceof View) && (view = (View) obj) != null) {
                                    ViewGroup viewGroup2 = this.h;
                                    if (viewGroup2 != null) {
                                        viewGroup2.setVisibility(0);
                                    }
                                    ViewGroup viewGroup3 = this.h;
                                    if (viewGroup3 != null) {
                                        viewGroup3.addView(view);
                                    }
                                }
                                InterfaceC915710ZpO interfaceC915710ZpO = this.i;
                                if (interfaceC915710ZpO != null) {
                                    interfaceC915710ZpO.start();
                                }
                            }
                        }
                    }
                    TextView textView = this.f;
                    if (textView != null) {
                        textView.setText(getContext().getString(R.string.__res_0x7f1151d6));
                    }
                    TextView textView2 = this.f;
                    if (textView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS59S0100000_22(this, 50));
                    }
                }
            };
        }
        if (i == 2) {
            return new C915730ZpQ(context);
        }
        if (i != 3) {
            return null;
        }
        return new AbstractC915740ZpR(context) { // from class: X.0ZpP
            public final SmartImageView f;
            public final SmartImageView g;
            public final SmartImageView h;
            public final TextView i;
            public final View j;
            public final ViewGroup k;
            public InterfaceC915710ZpO l;

            @Override // X.AbstractC915740ZpR
            public final void LIZIZ() {
                InterfaceC915710ZpO interfaceC915710ZpO = this.l;
                if (interfaceC915710ZpO != null) {
                    interfaceC915710ZpO.stop();
                }
                ViewGroup viewGroup = this.k;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                this.l = null;
            }

            @Override // X.AbstractC915740ZpR, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.bottomguide.v.LikeCountBottomGuideView", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_LikeCountBottomGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                TextView textView;
                ViewGroup viewGroup;
                SmartImageView smartImageView;
                SmartImageView smartImageView2;
                SmartImageView smartImageView3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21f4, this, true);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o3m);
                } else {
                    textView = null;
                }
                this.i = textView;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b8e);
                } else {
                    viewGroup = null;
                }
                this.k = viewGroup;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o3i);
                } else {
                    smartImageView = null;
                }
                this.f = smartImageView;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o3j);
                } else {
                    smartImageView2 = null;
                }
                this.g = smartImageView2;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    smartImageView3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o3k);
                } else {
                    smartImageView3 = null;
                }
                this.h = smartImageView3;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b8f);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                this.l = liveService != null ? liveService.getFakeDiggView(context) : null;
                setClipChildren(false);
            }

            public static void LIZLLL(ImageModel imageModel, SmartImageView smartImageView) {
                List<String> list;
                if (smartImageView == null) {
                    return;
                }
                smartImageView.setVisibility(0);
                if (imageModel != null) {
                    list = imageModel.mUrls;
                } else {
                    list = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                if (smartImageView instanceof LiveHalfImageView) {
                    ((LiveHalfImageView) smartImageView).invalidate();
                }
            }

            @Override // X.AbstractC915740ZpR
            public final void LIZ(VHPreviewContext vHPreviewContext, Aweme aweme) {
                boolean z;
                Integer numValueOf;
                View view;
                RoomAuthStatus roomAuthStatus;
                RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle;
                RoomAuthStatus.Style style;
                List<ImageModel> avatarIcons;
                ImageModel imageModel;
                ImageModel imageModel2;
                ImageModel imageModel3;
                RoomAuthStatus roomAuthStatus2;
                List<ImageModel> avatarIcons2;
                super.LIZ(vHPreviewContext, aweme);
                PreviewPromotion mPreviewPromotion = getMPreviewPromotion();
                if (mPreviewPromotion != null && (avatarIcons2 = mPreviewPromotion.getAvatarIcons()) != null && avatarIcons2.size() == 0) {
                    return;
                }
                Room mRoom = getMRoom();
                if (mRoom != null && (roomAuthStatus2 = mRoom.mRoomAuthStatus) != null && !roomAuthStatus2.enableDigg) {
                    z = true;
                } else {
                    z = false;
                }
                String text = null;
                if (z) {
                    View view2 = this.j;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    ViewGroup viewGroup = this.k;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                } else {
                    View view3 = this.j;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    View view4 = this.j;
                    if (view4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS35S0200000_22(this, vHPreviewContext, 45));
                    }
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 5, 7});
                    Room mRoom2 = getMRoom();
                    if (mRoom2 != null && (roomAuthStatus = mRoom2.mRoomAuthStatus) != null && (roomAuthSpecialStyle = roomAuthStatus.roomAuthSpecialStyle) != null && (style = roomAuthSpecialStyle.likeStyle) != null) {
                        numValueOf = Integer.valueOf(style.unableStyle);
                    } else {
                        numValueOf = null;
                    }
                    if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf)) {
                        Lazy lazy = ServiceCache.LIZ;
                        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                        if (liveService != null && Intrinsics.areEqual(liveService.getDiggScoreDegrade(), Boolean.FALSE)) {
                            Object obj = this.l;
                            if ((obj instanceof View) && (view = (View) obj) != null) {
                                ViewGroup viewGroup2 = this.k;
                                if (viewGroup2 != null) {
                                    viewGroup2.setVisibility(0);
                                }
                                ViewGroup viewGroup3 = this.k;
                                if (viewGroup3 != null) {
                                    viewGroup3.addView(view);
                                }
                            }
                            InterfaceC915710ZpO interfaceC915710ZpO = this.l;
                            if (interfaceC915710ZpO != null) {
                                interfaceC915710ZpO.start();
                            }
                        }
                    }
                }
                PreviewPromotion mPreviewPromotion2 = getMPreviewPromotion();
                if (mPreviewPromotion2 != null && (avatarIcons = mPreviewPromotion2.getAvatarIcons()) != null) {
                    if (avatarIcons.size() == 1) {
                        LIZLLL(avatarIcons.get(0), this.f);
                        SmartImageView smartImageView = this.g;
                        if (smartImageView != null) {
                            smartImageView.setVisibility(8);
                        }
                        SmartImageView smartImageView2 = this.h;
                        if (smartImageView2 != null) {
                            smartImageView2.setVisibility(8);
                        }
                    } else if (avatarIcons.size() == 2) {
                        LIZLLL(avatarIcons.get(0), this.f);
                        LIZLLL(avatarIcons.get(1), this.g);
                        SmartImageView smartImageView3 = this.h;
                        if (smartImageView3 != null) {
                            smartImageView3.setVisibility(8);
                        }
                    } else if (avatarIcons.size() >= 3) {
                        if (avatarIcons != null) {
                            imageModel = avatarIcons.get(0);
                        } else {
                            imageModel = null;
                        }
                        LIZLLL(imageModel, this.f);
                        if (avatarIcons != null) {
                            imageModel2 = avatarIcons.get(1);
                        } else {
                            imageModel2 = null;
                        }
                        LIZLLL(imageModel2, this.g);
                        if (avatarIcons != null) {
                            imageModel3 = avatarIcons.get(2);
                        } else {
                            imageModel3 = null;
                        }
                        LIZLLL(imageModel3, this.h);
                    }
                }
                TextView textView = this.i;
                if (textView != null) {
                    PreviewPromotion mPreviewPromotion3 = getMPreviewPromotion();
                    if (mPreviewPromotion3 != null) {
                        text = mPreviewPromotion3.getText();
                    }
                    textView.setText(text);
                }
            }
        };
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        Disposable disposableSubscribe;
        super.Wh();
        PublishSubject publishSubjectOnEvent = Eh().cl1().onEvent();
        if (publishSubjectOnEvent != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 477), 176))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    public final void clear() {
        Disposable disposable = this.u;
        if (disposable != null) {
            disposable.dispose();
        }
        AbstractC915740ZpR abstractC915740ZpR = this.v;
        if (abstractC915740ZpR != null) {
            abstractC915740ZpR.LIZIZ();
        }
        AbstractC916820ZrB.vi(this, true, 3);
        ViewGroup viewGroup = this.containerView;
        if ((viewGroup instanceof ViewGroup) && viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.containerView;
        if ((viewGroup2 instanceof ViewGroup) && viewGroup2 != null) {
            viewGroup2.setLayoutTransition(null);
        }
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
        clear();
        this.f10177t = false;
        PreviewPromotion previewPromotion = this.y;
        if (previewPromotion != null) {
            previewPromotion.setShow(true);
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(0.0f);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        boolean z = true;
        if (this.f10177t && C916540Zqj.LIZIZ().LIZLLL) {
            B++;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = ((Keva) this.z.getValue()).getLong("BOTTOM_GUIDE_LAST_BAN_TIME", 0L);
            if (jCurrentTimeMillis - j <= this.A) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notEnterRoomTimes = ");
            sb.append(B);
            sb.append("  当前时间 = ");
            sb.append(jCurrentTimeMillis);
            sb.append("  上次频控时间 ");
            sb.append(j);
            C1EWD.LIZJ(4, "BottomGuideWidget", StringBuilderCache.release(sb));
            if (B >= C916540Zqj.LIZIZ().LJ && z) {
                ((Keva) this.z.getValue()).storeLong("BOTTOM_GUIDE_LAST_BAN_TIME", System.currentTimeMillis());
            }
        }
        this.f10177t = false;
        clear();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0048 A[PHI: r8
      0x0048: PHI (r8v1 com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$Style) = 
      (r8v0 com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$Style)
      (r8v3 com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$Style)
      (r8v3 com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$Style)
     binds: [B:34:0x0045, B:16:0x001f, B:18:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zi() {
        /*
            r9 = this;
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r9.x
            r7 = 1
            r5 = 0
            if (r1 == 0) goto L98
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r1.mRoomAuthStatus
            if (r0 == 0) goto L98
            boolean r0 = r0.enableChat
            if (r0 != r7) goto L98
            r2 = 0
            if (r1 == 0) goto L44
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r1.mRoomAuthStatus
            if (r0 == 0) goto L44
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$RoomAuthSpecialStyle r0 = r0.roomAuthSpecialStyle
            if (r0 == 0) goto L44
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$Style r8 = r0.chatStyle
        L1b:
            com.bytedance.android.live.base.model.user.User r0 = r1.getOwner()
            if (r0 == 0) goto L48
            com.bytedance.android.live.base.model.user.FollowInfo r0 = r0.getFollowInfo()
            if (r0 == 0) goto L48
            long r3 = r0.followStatus
        L29:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.x
            if (r0 == 0) goto L42
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r0.mRoomAuthStatus
            if (r0 == 0) goto L42
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$RoomAuthSpecialStyle r0 = r0.roomAuthSpecialStyle
            if (r0 == 0) goto L42
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus$Style r0 = r0.chatStyle
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.content
        L3b:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L4b
            return r5
        L42:
            r0 = r2
            goto L3b
        L44:
            r8 = r2
            if (r1 == 0) goto L48
            goto L1b
        L48:
            r3 = -1
            goto L29
        L4b:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r1 = r0.getUid()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.x
            if (r0 == 0) goto L5f
            java.lang.String r2 = r0.getAnchorId()
        L5f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L66
            return r5
        L66:
            if (r8 == 0) goto L96
            int r0 = r8.anchorSwitch
            if (r0 != r7) goto L6d
            return r7
        L6d:
            int r1 = r8.anchorSwitch
            r0 = 3
            if (r1 != r0) goto L82
            r0 = 1
        L73:
            r5 = 2
            if (r0 == 0) goto L84
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L84
            r1 = 3
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L84
            return r7
        L82:
            r0 = 0
            goto L73
        L84:
            if (r8 == 0) goto L96
            int r1 = r8.anchorSwitch
            r0 = 5
            if (r1 != r0) goto L96
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L96
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L96
            return r7
        L96:
            r7 = 0
            return r7
        L98:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget.zi():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x018e  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yh() {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget.Yh():void");
    }

    public final boolean Ci(Room room) {
        EpisodeMod episodeMod;
        if (room != null) {
            this.x = room;
        }
        Room room2 = this.x;
        if (room2 != null && room2.isMediaRoom()) {
            return true;
        }
        Room room3 = this.x;
        if (room3 != null) {
            PaidLiveData paidLiveData = room3.paidLiveData;
            if (paidLiveData != null && paidLiveData.paidType == 1) {
                return true;
            }
            EpisodeExtraInfo episodeExtraInfo = room3.episodeExtra;
            if (episodeExtraInfo != null && (episodeMod = episodeExtraInfo.mod) != null && episodeMod.episodeStage > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        Aweme aweme;
        PreviewExposeData previewExposeData;
        PreviewPromotion previewPromotion;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        PreviewPromotion previewPromotion2 = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.w = aweme;
        this.x = room;
        if (room != null && (previewExposeData = room.exposeData) != null && (previewPromotion = previewExposeData.getPreviewPromotion()) != null) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(previewPromotion);
            if (flexOriginInstance instanceof PreviewPromotion) {
                previewPromotion2 = (PreviewPromotion) flexOriginInstance;
            }
        }
        this.y = previewPromotion2;
    }

    @Override // X.AbstractC916820ZrB, X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        if ((!Ci(room) && C916540Zqj.LIZIZ().LIZ) || Ci(room)) {
            return true;
        }
        C1EWD.LIZJ(4, "BottomGuideWidget", "未命中实验");
        return false;
    }
}
