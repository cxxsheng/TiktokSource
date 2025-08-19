package com.ss.android.ugc.aweme.commercialize.service;

import X.AbstractViewOnClickListenerC2164708Ti;
import X.AnonymousClass1086;
import X.AnonymousClass1087;
import X.C10W6;
import X.C2227308hI;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.AvatarDecoration;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class AvatarDecorationViewService extends DummyImageDisplayListener implements IAvatarDecorationViewService {
    public View LIZIZ;
    public boolean LIZJ;
    public String LJIIIZ;
    public Animatable LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 152));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 154));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 156));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 153));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 155));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 151));
    public float LJIILIIL = 1.0f;

    public static AvatarDecorationViewService LJIIJ() {
        return new AvatarDecorationViewService();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    public final void LIZ() {
        this.LJIIL = true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    public final void LIZIZ() {
        this.LJIIJJI = false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    public final void LJII() {
        this.LJIILIIL = 1.3f;
    }

    public static IAvatarDecorationViewService LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAvatarDecorationViewService.class, false);
        if (serviceFromMap != null) {
            return (IAvatarDecorationViewService) serviceFromMap;
        }
        return new AvatarDecorationViewService();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    public final void LJI() {
        this.LJIIJ = null;
        this.LJIIIZ = null;
        if (this.LIZIZ == null) {
            return;
        }
        ViewUtils.LJIILJJIL(false, this.LIZLLL.getValue(), this.LJ.getValue(), this.LJFF.getValue(), this.LJI.getValue(), this.LJII.getValue());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    public final String LJIIIIZZ(User user) {
        if (this.LIZJ) {
            return "";
        }
        if (C10W6.LJIL(user)) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    public final void LJ(View rootView, boolean z) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZIZ = rootView;
        this.LIZJ = z;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        LJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    public final void LJFF(String eventName, String str, String enterFrom) {
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        User userLIZJ = C10W6.LIZJ();
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("author_id", userLIZJ.getUid());
        pairArr[1] = TuplesKt.to("target_id", str);
        pairArr[2] = TuplesKt.to("enter_from", enterFrom);
        Long lLIZ = AnonymousClass1086.LIZ(userLIZJ);
        if (lLIZ != null) {
            string = lLIZ.toString();
        } else {
            string = null;
        }
        pairArr[3] = TuplesKt.to("pendant_id", string);
        pairArr[4] = TuplesKt.to("activity_id", AnonymousClass1086.LIZIZ(userLIZJ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.commercialize.service.AvatarDecorationViewService", "com.ss.android.ugc.aweme.commercialize.service.AvatarDecorationViewService", "sendLog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.profile.model.User r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.service.AvatarDecorationViewService.LIZLLL(com.ss.android.ugc.aweme.profile.model.User, java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService
    public final void LIZJ(User user, Context context, final AbstractViewOnClickListenerC2164708Ti abstractViewOnClickListenerC2164708Ti) {
        final AvatarDecoration avatarDecorationLIZJ;
        final RemoteImageView remoteImageView;
        String dynamicSourceUrlProfile;
        List<String> urlList;
        String str;
        final int iDp2px;
        if (user != null) {
            avatarDecorationLIZJ = AnonymousClass1086.LIZJ(user);
        } else {
            avatarDecorationLIZJ = null;
        }
        if (this.LIZIZ == null) {
            return;
        }
        IAvatarDecorationViewService.LIZ.getClass();
        if (AnonymousClass1087.LIZIZ(user) && avatarDecorationLIZJ != null) {
            int positionType = avatarDecorationLIZJ.getPositionType();
            if (positionType != 0) {
                if (positionType != 1) {
                    if (positionType != 2) {
                        if (positionType != 3) {
                            if (positionType == 4) {
                                remoteImageView = (RemoteImageView) this.LJII.getValue();
                            } else {
                                return;
                            }
                        } else {
                            remoteImageView = (RemoteImageView) this.LIZLLL.getValue();
                        }
                    } else {
                        remoteImageView = (RemoteImageView) this.LJ.getValue();
                    }
                } else {
                    remoteImageView = (RemoteImageView) this.LJI.getValue();
                }
            } else {
                remoteImageView = (RemoteImageView) this.LJFF.getValue();
            }
            if (remoteImageView != null) {
                if (this.LJIIL) {
                    int positionType2 = avatarDecorationLIZJ.getPositionType();
                    if (positionType2 != 0) {
                        if (positionType2 != 2) {
                            if (positionType2 != 3) {
                                if (positionType2 == 4) {
                                    ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
                                    if (layoutParams != null) {
                                        layoutParams.width = (int) UIUtils.dip2Px(context, this.LJIILIIL * 99.0f);
                                    }
                                    ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
                                    if (layoutParams2 != null) {
                                        layoutParams2.height = (int) UIUtils.dip2Px(context, this.LJIILIIL * 124.0f);
                                    }
                                    if (remoteImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                                        ViewGroup.LayoutParams layoutParams3 = remoteImageView.getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) UIUtils.dip2Px(context, this.LJIILIIL * (-35.0f));
                                    }
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams4 = remoteImageView.getLayoutParams();
                                if (layoutParams4 != null) {
                                    layoutParams4.width = (int) UIUtils.dip2Px(context, this.LJIILIIL * 86.0f);
                                }
                                ViewGroup.LayoutParams layoutParams5 = remoteImageView.getLayoutParams();
                                if (layoutParams5 != null) {
                                    layoutParams5.height = (int) UIUtils.dip2Px(context, this.LJIILIIL * 67.0f);
                                }
                                if (remoteImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                                    ViewGroup.LayoutParams layoutParams6 = remoteImageView.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = (int) UIUtils.dip2Px(context, this.LJIILIIL * (-29.0f));
                                }
                            }
                        } else {
                            ViewGroup.LayoutParams layoutParams7 = remoteImageView.getLayoutParams();
                            if (layoutParams7 != null) {
                                layoutParams7.width = (int) UIUtils.dip2Px(context, 82.0f);
                            }
                            ViewGroup.LayoutParams layoutParams8 = remoteImageView.getLayoutParams();
                            if (layoutParams8 != null) {
                                layoutParams8.height = (int) UIUtils.dip2Px(context, 58.0f);
                            }
                            if (remoteImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                                ViewGroup.LayoutParams layoutParams9 = remoteImageView.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams9, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ((ViewGroup.MarginLayoutParams) layoutParams9).topMargin = (int) UIUtils.dip2Px(context, -20.0f);
                            }
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams10 = remoteImageView.getLayoutParams();
                        if (layoutParams10 != null) {
                            layoutParams10.width = (int) UIUtils.dip2Px(context, 78.0f);
                        }
                        ViewGroup.LayoutParams layoutParams11 = remoteImageView.getLayoutParams();
                        if (layoutParams11 != null) {
                            layoutParams11.height = (int) UIUtils.dip2Px(context, 70.0f);
                        }
                        if (remoteImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.LayoutParams layoutParams12 = remoteImageView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams12, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams12).topMargin = (int) UIUtils.dip2Px(context, -31.0f);
                        }
                    }
                } else if (this.LJIIJJI) {
                    int positionType3 = avatarDecorationLIZJ.getPositionType();
                    if (positionType3 != 0) {
                        if (positionType3 != 2) {
                            if (positionType3 == 3) {
                                ViewGroup.LayoutParams layoutParams13 = remoteImageView.getLayoutParams();
                                if (layoutParams13 != null) {
                                    layoutParams13.width = (int) UIUtils.dip2Px(context, 115.0f);
                                }
                                ViewGroup.LayoutParams layoutParams14 = remoteImageView.getLayoutParams();
                                if (layoutParams14 != null) {
                                    layoutParams14.height = (int) UIUtils.dip2Px(context, 90.0f);
                                }
                                if (remoteImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                                    ViewGroup.LayoutParams layoutParams15 = remoteImageView.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams15, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    ((ViewGroup.MarginLayoutParams) layoutParams15).topMargin = (int) UIUtils.dip2Px(context, -39.0f);
                                }
                            }
                        } else {
                            ViewGroup.LayoutParams layoutParams16 = remoteImageView.getLayoutParams();
                            if (layoutParams16 != null) {
                                layoutParams16.width = (int) UIUtils.dip2Px(context, 108.0f);
                            }
                            ViewGroup.LayoutParams layoutParams17 = remoteImageView.getLayoutParams();
                            if (layoutParams17 != null) {
                                layoutParams17.height = (int) UIUtils.dip2Px(context, 78.0f);
                            }
                            if (remoteImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                                ViewGroup.LayoutParams layoutParams18 = remoteImageView.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams18, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ((ViewGroup.MarginLayoutParams) layoutParams18).topMargin = (int) UIUtils.dip2Px(context, -28.0f);
                            }
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams19 = remoteImageView.getLayoutParams();
                        if (layoutParams19 != null) {
                            layoutParams19.width = (int) UIUtils.dip2Px(context, 106.0f);
                        }
                        ViewGroup.LayoutParams layoutParams20 = remoteImageView.getLayoutParams();
                        if (layoutParams20 != null) {
                            layoutParams20.height = (int) UIUtils.dip2Px(context, 94.0f);
                        }
                        if (remoteImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.LayoutParams layoutParams21 = remoteImageView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams21, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ((ViewGroup.MarginLayoutParams) layoutParams21).topMargin = (int) UIUtils.dip2Px(context, -41.0f);
                        }
                    }
                }
                String str2 = this.LJIIIZ;
                if (str2 == null || !Intrinsics.areEqual(str2, AnonymousClass1087.LIZ(avatarDecorationLIZJ))) {
                    this.LJIIJ = null;
                    this.LJIIIZ = AnonymousClass1087.LIZ(avatarDecorationLIZJ);
                    if (this.LIZJ) {
                        dynamicSourceUrlProfile = avatarDecorationLIZJ.dynamicSourceUrlFeed;
                    } else {
                        dynamicSourceUrlProfile = avatarDecorationLIZJ.getDynamicSourceUrlProfile();
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(dynamicSourceUrlProfile)) {
                        if (dynamicSourceUrlProfile == null) {
                            str = "";
                        } else {
                            str = dynamicSourceUrlProfile;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                        lightenImageRequestBuilderLoad.with(context);
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        lightenImageRequestBuilderLoad.autoPlayAnimations(!this.LIZJ);
                        lightenImageRequestBuilderLoad.intoImageView(remoteImageView);
                        lightenImageRequestBuilderLoad.display(this);
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(avatarDecorationLIZJ.getSourceUrl()));
                        lightenImageRequestBuilderLoad2.with(context);
                        lightenImageRequestBuilderLoad2.intoImageView(remoteImageView);
                        lightenImageRequestBuilderLoad2.display(this);
                    }
                    if (dynamicSourceUrlProfile == null || StringsKt__StringsKt.isBlank(dynamicSourceUrlProfile)) {
                        UrlModel sourceUrl = avatarDecorationLIZJ.getSourceUrl();
                        if (sourceUrl != null && (urlList = sourceUrl.getUrlList()) != null) {
                            Iterator<T> it = urlList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (StringUtilsKt.isNonNullOrEmpty((String) next)) {
                                    if (next == null) {
                                        break;
                                    }
                                }
                            }
                        }
                        LJI();
                    } else {
                        for (ImageView imageView : SequencesKt___SequencesKt.filter((Sequence) this.LJIIIIZZ.getValue(), new ALambdaS913S0100000_29((View) remoteImageView, 288))) {
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                        }
                        remoteImageView.setVisibility(0);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, null);
                remoteImageView.setClickable(false);
                if (abstractViewOnClickListenerC2164708Ti.a == null && abstractViewOnClickListenerC2164708Ti.b == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, abstractViewOnClickListenerC2164708Ti);
                } else {
                    ViewGroup.LayoutParams layoutParams22 = remoteImageView.getLayoutParams();
                    if (layoutParams22 instanceof FrameLayout.LayoutParams) {
                        iDp2px = UnitUtils.dp2px(16.0d) + Math.abs(((FrameLayout.LayoutParams) layoutParams22).topMargin);
                    } else {
                        iDp2px = UnitUtils.dp2px(56.0d);
                    }
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(remoteImageView, new View.OnTouchListener() { // from class: X.08Nt
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1 || motionEvent.getY() >= iDp2px || remoteImageView.getVisibility() != 0) {
                                    return false;
                                }
                                abstractViewOnClickListenerC2164708Ti.onClick(remoteImageView);
                                return true;
                            }
                            if (motionEvent.getY() >= iDp2px) {
                                return false;
                            }
                            return true;
                        }
                    });
                }
                remoteImageView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.10Mk
                    @Override // android.view.View.AccessibilityDelegate
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(avatarDecorationLIZJ.getName());
                        sb.append("头像挂件");
                        info.setText(StringBuilderCache.release(sb));
                    }
                });
                return;
            }
            return;
        }
        LJI();
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        if (this.LIZJ && animatable != null) {
            this.LJIIJ = animatable;
            if (animatable instanceof AnimatedDrawable2) {
                AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                final int frameCount = animatedDrawable2.getFrameCount();
                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ZsN
                    public int a = -1;

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                        super.onAnimationStart(animatedDrawable22);
                        this.a = -1;
                    }

                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                        if (this.a <= i && i < frameCount - 1) {
                            this.a = i;
                        } else {
                            if (animatedDrawable22 == null) {
                                return;
                            }
                            animatedDrawable22.stop();
                        }
                    }
                });
            }
            animatable.start();
        }
    }
}
