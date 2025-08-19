package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view;

import X.AbstractC1739910vGk;
import X.C0LKU;
import X.C1734850v8a;
import X.C1737250vCS;
import X.C1739600vGF;
import X.C1746130vQm;
import X.C1752560vb9;
import X.C1752580vbB;
import X.C1752590vbC;
import X.C1844710xzm;
import X.C1883590z0U;
import X.C1883600z0V;
import X.C847820X7p;
import Y.ACListenerS16S0200000_2;
import Y.ATListenerS443S0200000_2;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.experiment.AbEmojiFlashingBlackListSettings;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiPanelFirstFrameMobSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMEmojiPanelStopAnimatedExp;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class BigEmoticonHolder extends RecyclerView.ViewHolder {
    public final EmojiChooseParams a;
    public final AbstractC1739910vGk b;
    public BaseEmoji c;
    public final boolean d;
    public final RemoteImageView e;
    public final TextView f;
    public final RemoteImageView g;
    public final FrameLayout h;
    public IEmojiType i;
    public final Context j;
    public final Drawable k;
    public final Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9691m;
    public final Lazy n;

    public static boolean s2(int i) {
        return i == R.drawable.__res_0x7f081bfe || i == R.drawable.__res_0x7f081c03 || i == R.drawable.__res_0x7f081bff || i == R.drawable.__res_0x7f081c00 || i == R.drawable.__res_0x7f081c01;
    }

    public final TextView getTitleTv() {
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        return this.f;
    }

    public static boolean v2() {
        C1746130vQm c1746130vQmUserFrescoImCache;
        IIMInternalService.Companion.getClass();
        IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
        if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null) {
            return c1746130vQmUserFrescoImCache.LIZ;
        }
        return false;
    }

    public final void reset() {
        RemoteImageView remoteImageViewR2 = r2();
        if (remoteImageViewR2 != null) {
            remoteImageViewR2.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.g;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        RemoteImageView remoteImageView2 = this.g;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        TextView titleTv = getTitleTv();
        if (titleTv != null) {
            titleTv.setVisibility(8);
        }
        this.itemView.setVisibility(0);
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    public final RemoteImageView r2() {
        RemoteImageView remoteImageView;
        int i;
        if (t2(this.c)) {
            RemoteImageView remoteImageView2 = this.e;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(8);
            }
        } else if (!this.d) {
            RemoteImageView remoteImageView3 = this.e;
            if (remoteImageView3 != null) {
                remoteImageView3.setVisibility(0);
            }
        } else {
            BaseEmoji baseEmoji = this.c;
            if (baseEmoji != null && ((baseEmoji.getDetailEmoji() != null || s2(baseEmoji.LIZ) || u2(baseEmoji.LIZ, this.a.getCallerType()) || (i = baseEmoji.LIZ) == R.drawable.__res_0x7f081c05 || i == R.drawable.__res_0x7f081c06) && this.d && (remoteImageView = this.e) != null)) {
                remoteImageView.setVisibility(0);
            }
        }
        return this.e;
    }

    public final boolean t2(BaseEmoji baseEmoji) {
        Emoji detailEmoji;
        Emoji detailEmoji2;
        BaseEmoji baseEmoji2;
        Emoji detailEmoji3;
        UrlModel animateUrl;
        List<String> urlList;
        if (baseEmoji != null && (detailEmoji = baseEmoji.getDetailEmoji()) != null && detailEmoji.getStickerType() == 23) {
            BaseEmoji baseEmoji3 = this.c;
            if (baseEmoji3 == null || (detailEmoji2 = baseEmoji3.getDetailEmoji()) == null || detailEmoji2.getAnimateUrl() == null || (baseEmoji2 = this.c) == null || (detailEmoji3 = baseEmoji2.getDetailEmoji()) == null || (animateUrl = detailEmoji3.getAnimateUrl()) == null || (urlList = animateUrl.getUrlList()) == null || urlList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C1752580vbB q2(BaseEmoji baseEmoji) {
        int iLIZIZ;
        String staticType;
        boolean zLIZIZ = C1752560vb9.LIZIZ("emoji_panel");
        String strLIZJ = null;
        if (!zLIZIZ && !EmojiPanelFirstFrameMobSetting.LIZ()) {
            return null;
        }
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        IEmojiType iEmojiType = this.i;
        if (iEmojiType != null) {
            iLIZIZ = iEmojiType.LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        String strLJFF = EmojiBusinessMobHelper.LJFF(iLIZIZ, baseEmoji, null);
        Boolean bool = Boolean.FALSE;
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        if (detailEmoji != null) {
            staticType = detailEmoji.getStaticType();
        } else {
            staticType = null;
        }
        Boolean boolValueOf = Boolean.valueOf(this.b.LJ);
        IEmojiType iEmojiType2 = this.i;
        if (iEmojiType2 != null) {
            strLIZJ = iEmojiType2.LIZJ();
        }
        return C1752560vb9.LIZ(new C1752590vbC("emoji_panel", strLJFF, bool, staticType, false, boolValueOf, zLIZIZ, strLIZJ, new BaseControllerListener<ImageInfo>() { // from class: X.0vGE
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Integer numValueOf;
                BigEmoticonHolder bigEmoticonHolder = this.LIZ;
                if (bigEmoticonHolder.d && (animatable instanceof AnimatedDrawable2)) {
                    AbsEmoticonPage<?> absEmoticonPageLIZ = bigEmoticonHolder.b.LIZ.LIZ();
                    Integer numValueOf2 = null;
                    if (absEmoticonPageLIZ != null) {
                        numValueOf = Integer.valueOf(absEmoticonPageLIZ.LIZIZ());
                    } else {
                        numValueOf = null;
                    }
                    IEmojiType iEmojiType3 = this.LIZ.i;
                    if (iEmojiType3 != null) {
                        numValueOf2 = Integer.valueOf(iEmojiType3.LIZIZ());
                    }
                    if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        AbstractC1739910vGk abstractC1739910vGk = this.LIZ.b;
                        if (abstractC1739910vGk.LJ && abstractC1739910vGk.LIZ.LJIILJJIL.getValue().booleanValue()) {
                            ((AnimatedDrawable2) animatable).start();
                        }
                    }
                }
            }
        }, 48));
    }

    public static boolean u2(int i, int i2) {
        if (1 == i2) {
            if (i != R.drawable.__res_0x7f081c1c) {
                return false;
            }
        } else if (i != R.drawable.__res_0x7f081c1b) {
            return false;
        }
        return true;
    }

    public final void m2(BaseEmoji baseEmoji, AbstractC1739910vGk baseEmojiType) {
        int width;
        int width2;
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        Intrinsics.checkNotNullParameter(baseEmojiType, "baseEmojiType");
        int iLIZIZ = baseEmojiType.LIZIZ();
        if (iLIZIZ != 1) {
            if (iLIZIZ != 8) {
                if (iLIZIZ != 10) {
                    if (iLIZIZ != 17) {
                        int height = 68;
                        if (iLIZIZ != 3) {
                            if (iLIZIZ != 4) {
                                if (s2(baseEmoji.LIZ) && r2() != null) {
                                    RemoteImageView remoteImageViewR2 = r2();
                                    Intrinsics.checkNotNull(remoteImageViewR2);
                                    Context ctx = this.j;
                                    Intrinsics.checkNotNullExpressionValue(ctx, "ctx");
                                    p2(remoteImageViewR2, ctx, baseEmoji.LIZ, this.f9691m, this.f9691m);
                                    return;
                                }
                                RemoteImageView remoteImageViewR22 = r2();
                                int i = this.f9691m;
                                int i2 = this.f9691m;
                                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                                l2(remoteImageViewR22, baseEmoji, i, i2, EmojiBusinessMobHelper.LJFF(baseEmojiType.LIZIZ(), baseEmoji, null), baseEmojiType.LIZIZ());
                                return;
                            }
                            IIMInternalService.Companion.getClass();
                            IImEmojiService emojiService = C1844710xzm.LIZ().getEmojiService();
                            Emoji detailEmoji = baseEmoji.getDetailEmoji();
                            if (detailEmoji != null) {
                                width2 = detailEmoji.getWidth();
                            } else {
                                width2 = 68;
                            }
                            Emoji detailEmoji2 = baseEmoji.getDetailEmoji();
                            if (detailEmoji2 != null) {
                                height = detailEmoji2.getHeight();
                            }
                            Pair<Integer, Integer> pairLJIILL = emojiService.LJIILL(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, width2, height);
                            RemoteImageView remoteImageViewR23 = r2();
                            if (remoteImageViewR23 == null) {
                                return;
                            }
                            if (u2(baseEmoji.LIZ, this.a.getCallerType())) {
                                if (1 == this.a.getCallerType() && this.a.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                                    Context ctx2 = this.j;
                                    Intrinsics.checkNotNullExpressionValue(ctx2, "ctx");
                                    remoteImageViewR23.setColorFilter(new PorterDuffColorFilter(C847820X7p.LIZJ(R.color.TextPrimary, ctx2), PorterDuff.Mode.SRC_ATOP));
                                }
                                Context ctx3 = this.j;
                                Intrinsics.checkNotNullExpressionValue(ctx3, "ctx");
                                p2(remoteImageViewR23, ctx3, baseEmoji.LIZ, this.f9691m, this.f9691m);
                                return;
                            }
                            if (baseEmoji.getDetailEmoji() != null) {
                                l2(r2(), baseEmoji, pairLJIILL.getFirst().intValue(), pairLJIILL.getSecond().intValue(), "recommend_emoji", 4);
                                return;
                            } else {
                                this.itemView.setVisibility(8);
                                remoteImageViewR23.setVisibility(8);
                                return;
                            }
                        }
                        IIMInternalService.Companion.getClass();
                        IImEmojiService emojiService2 = C1844710xzm.LIZ().getEmojiService();
                        Emoji detailEmoji3 = baseEmoji.getDetailEmoji();
                        if (detailEmoji3 != null) {
                            width = detailEmoji3.getWidth();
                        } else {
                            width = 68;
                        }
                        Emoji detailEmoji4 = baseEmoji.getDetailEmoji();
                        if (detailEmoji4 != null) {
                            height = detailEmoji4.getHeight();
                        }
                        Pair<Integer, Integer> pairLJIILL2 = emojiService2.LJIILL(501, width, height);
                        RemoteImageView remoteImageViewR24 = r2();
                        if (remoteImageViewR24 == null) {
                            return;
                        }
                        if (s2(baseEmoji.LIZ)) {
                            Context ctx4 = this.j;
                            Intrinsics.checkNotNullExpressionValue(ctx4, "ctx");
                            p2(remoteImageViewR24, ctx4, baseEmoji.LIZ, this.f9691m, this.f9691m);
                            return;
                        }
                        if (baseEmoji.LJIIJ == 12) {
                            remoteImageViewR24.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f081c08);
                        }
                        Emoji detailEmoji5 = baseEmoji.getDetailEmoji();
                        if (detailEmoji5 != null) {
                            File file = new File(C1734850v8a.LJ(), C1734850v8a.LJFF(detailEmoji5));
                            if (file.exists()) {
                                boolean zLJFF = C1739600vGF.LJFF(detailEmoji5);
                                String absolutePath = file.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                o2(remoteImageViewR24, baseEmoji, absolutePath, zLJFF, this.f9691m, this.f9691m, "favorite_emoji", 3);
                                return;
                            }
                            l2(remoteImageViewR24, baseEmoji, pairLJIILL2.getFirst().intValue(), pairLJIILL2.getSecond().intValue(), "favorite_emoji", 3);
                            return;
                        }
                        this.itemView.setVisibility(8);
                        remoteImageViewR24.setVisibility(8);
                        return;
                    }
                    RemoteImageView remoteImageViewR25 = r2();
                    if (remoteImageViewR25 == null) {
                        return;
                    }
                    int i3 = baseEmoji.LIZ;
                    if (i3 != R.drawable.__res_0x7f081c05 && i3 != R.drawable.__res_0x7f081c06) {
                        if (C0LKU.LIZ().LIZLLL()) {
                            RemoteImageView remoteImageViewR26 = r2();
                            int i4 = this.f9691m;
                            j2(remoteImageViewR26, baseEmoji, i4, i4, "avatar", 17);
                            return;
                        }
                        l2(r2(), baseEmoji, this.f9691m, this.f9691m, "avatar", 17);
                        return;
                    }
                    Context ctx5 = this.j;
                    Intrinsics.checkNotNullExpressionValue(ctx5, "ctx");
                    p2(remoteImageViewR25, ctx5, baseEmoji.LIZ, this.f9691m, this.f9691m);
                    return;
                }
                if (t2(baseEmoji)) {
                    this.h.setVisibility(0);
                    RemoteImageView remoteImageViewR27 = r2();
                    if (remoteImageViewR27 == null) {
                        return;
                    }
                    remoteImageViewR27.setVisibility(8);
                    return;
                }
                this.h.setVisibility(8);
                k2(baseEmoji, baseEmojiType, true);
                return;
            }
            RemoteImageView remoteImageViewR28 = r2();
            if (remoteImageViewR28 == null) {
                return;
            }
            Emoji detailEmoji6 = baseEmoji.getDetailEmoji();
            if (detailEmoji6 != null) {
                String staticType = detailEmoji6.getStaticType();
                boolean zLJFF2 = C1739600vGF.LJFF(detailEmoji6);
                InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
                String strLJIIL = C1737250vCS.LIZ.LJIIL(detailEmoji6.getDisplayName(), staticType);
                if (strLJIIL.length() > 0 && new File(strLJIIL).exists()) {
                    int iLIZIZ2 = baseEmojiType.LIZIZ();
                    o2(remoteImageViewR28, baseEmoji, strLJIIL, zLJFF2, this.f9691m, this.f9691m, EmojiBusinessMobHelper.LJFF(iLIZIZ2, baseEmoji, null), iLIZIZ2);
                    return;
                }
            }
            k2(baseEmoji, baseEmojiType, false);
            return;
        }
        if (TextUtils.isEmpty(baseEmoji.getText()) && baseEmoji.LIZ <= 0 && TextUtils.isEmpty(baseEmoji.getLocalFilePath())) {
            this.itemView.setVisibility(8);
        } else {
            if (r2() == null) {
                return;
            }
            EmojiViewHelper.LIZ(r2(), baseEmoji);
        }
    }

    public final void i2(Function1<? super BaseEmoji, Unit> clickCallback, final Function1<? super BaseEmoji, Boolean> longClickCallback, Function2<? super BaseEmoji, ? super MotionEvent, Boolean> touchCallback) {
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        Intrinsics.checkNotNullParameter(longClickCallback, "longClickCallback");
        Intrinsics.checkNotNullParameter(touchCallback, "touchCallback");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS16S0200000_2(this, clickCallback, 462));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: X.05bB
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1425005bB.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1425005bB viewOnLongClickListenerC1425005bB, View view) {
                boolean zBooleanValue;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1425005bB.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.ba.v.BigEmoticonHolder$bindClickEvent$2", "com_ss_android_ugc_aweme_emoji_emoticonpanel_page_base_view_BigEmoticonHolder$bindClickEvent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (viewOnLongClickListenerC1425005bB.a.r2() != null) {
                    BaseEmoji baseEmoji = viewOnLongClickListenerC1425005bB.a.c;
                    if (baseEmoji == null) {
                        CrashlyticsWrapper.catchException(new NullPointerException("baseEmoji null"));
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = longClickCallback.invoke(baseEmoji).booleanValue();
                    }
                } else {
                    zBooleanValue = false;
                }
                Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new ATListenerS443S0200000_2(this, touchCallback, 1));
    }

    public final void k2(BaseEmoji baseEmoji, AbstractC1739910vGk abstractC1739910vGk, boolean z) {
        int iLIZIZ = abstractC1739910vGk.LIZIZ();
        String strLJFF = EmojiBusinessMobHelper.LJFF(iLIZIZ, baseEmoji, null);
        if (z) {
            RemoteImageView remoteImageViewR2 = r2();
            int i = this.f9691m;
            j2(remoteImageViewR2, baseEmoji, i, i, strLJFF, iLIZIZ);
            return;
        }
        l2(r2(), baseEmoji, this.f9691m, this.f9691m, strLJFF, iLIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigEmoticonHolder(View itemView, EmojiChooseParams params, AbstractC1739910vGk pageVM) {
        boolean z;
        int i;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageVM, "pageVM");
        this.a = params;
        this.b = pageVM;
        if (IMEmojiPanelStopAnimatedExp.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hl3);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.g = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hmk);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hk9);
        Context context = itemView.getContext();
        this.j = context;
        Context context2 = itemView.getContext();
        if (params.lightDarkMode && TiktokSkinHelper.isNightMode()) {
            i = R.color.__res_0x7f060510;
        } else {
            i = R.color.__res_0x7f060d25;
        }
        this.k = AppCompatResources.getDrawable(context2, i);
        this.l = AppCompatResources.getDrawable(itemView.getContext(), R.drawable.__res_0x7f081bdf);
        this.f9691m = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070581);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 17));
        RemoteImageView remoteImageViewR2 = r2();
        if (remoteImageViewR2 != null) {
            remoteImageViewR2.setDrawingCacheEnabled(true);
        }
    }

    public void h2(BaseEmoji baseEmoji, boolean z, AbstractC1739910vGk baseEmojiType) {
        String strRelease;
        String strRelease2;
        TextView titleTv;
        String strLIZIZ;
        TextView titleTv2;
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        Intrinsics.checkNotNullParameter(baseEmojiType, "baseEmojiType");
        reset();
        this.c = baseEmoji;
        this.i = baseEmojiType;
        m2(baseEmoji, baseEmojiType);
        if (z) {
            if (baseEmojiType.LIZIZ() == 17 && Intrinsics.areEqual(baseEmoji.getText(), this.j.getString(R.string.__res_0x7f112b1e)) && (titleTv2 = getTitleTv()) != null) {
                titleTv2.setText(baseEmoji.getText());
            }
            if (baseEmoji.LIZ()) {
                AIEmojiModel aIEmojiModel = AIEmojiModel.LIZ;
                if (!AIEmojiModel.LJ(baseEmoji.getDetailEmoji()) && (titleTv = getTitleTv()) != null) {
                    Emoji detailEmoji = baseEmoji.getDetailEmoji();
                    if (detailEmoji != null) {
                        strLIZIZ = C1739600vGF.LIZIZ(detailEmoji);
                    } else {
                        strLIZIZ = null;
                    }
                    titleTv.setText(strLIZIZ);
                }
            }
        }
        if (baseEmoji.LIZ()) {
            Emoji detailEmoji2 = baseEmoji.getDetailEmoji();
            if (detailEmoji2 != null && detailEmoji2.isSpecialEmojiType() && !detailEmoji2.isPermanentSpecialEmojiType()) {
                RemoteImageView remoteImageView = this.g;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(0);
                }
                RemoteImageView remoteImageView2 = this.g;
                if (remoteImageView2 != null) {
                    remoteImageView2.setVisibility(0);
                }
            } else {
                RemoteImageView remoteImageView3 = this.g;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(0);
                }
                RemoteImageView remoteImageView4 = this.g;
                if (remoteImageView4 != null) {
                    remoteImageView4.setVisibility(8);
                }
            }
        }
        int iLIZIZ = baseEmojiType.LIZIZ();
        if (iLIZIZ != 3) {
            if (iLIZIZ != 4 && iLIZIZ != 6) {
                View view = this.itemView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(baseEmoji.getText());
                sb.append(", ");
                sb.append(this.itemView.getContext().getString(R.string.__res_0x7f11016b));
                view.setContentDescription(StringBuilderCache.release(sb));
                return;
            }
            if (u2(baseEmoji.LIZ, this.a.getCallerType())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.j.getString(R.string.__res_0x7f112aad));
                sb2.append(", ");
                sb2.append(this.j.getString(R.string.__res_0x7f11016b));
                strRelease2 = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.j.getString(R.string.__res_0x7f112aaa));
                sb3.append(", ");
                sb3.append(this.j.getString(R.string.__res_0x7f11016b));
                strRelease2 = StringBuilderCache.release(sb3);
            }
            this.itemView.setContentDescription(strRelease2);
            return;
        }
        if (!baseEmoji.LIZ()) {
            return;
        }
        if (s2(baseEmoji.LIZ)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.j.getString(R.string.__res_0x7f112aaf));
            sb4.append(", ");
            sb4.append(this.j.getString(R.string.__res_0x7f11016b));
            strRelease = StringBuilderCache.release(sb4);
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(this.j.getString(R.string.__res_0x7f112aae));
            sb5.append(getPosition());
            sb5.append(", ");
            sb5.append(this.j.getString(R.string.__res_0x7f11016b));
            strRelease = StringBuilderCache.release(sb5);
        }
        this.itemView.setContentDescription(strRelease);
    }

    public final void p2(RemoteImageView remoteImageView, Context context, int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(context.getPackageName());
        sb.append('/');
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        LoadParams.Builder builder = new LoadParams.Builder(remoteImageView);
        Drawable drawable = this.k;
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LJIIZILJ = drawable;
        loadParams.LIZLLL = i2;
        loadParams.LJ = i3;
        loadParams.LIZJ = strRelease;
        C1883600z0V.LIZLLL(builder.LIZ());
    }

    public final void j2(RemoteImageView remoteImageView, BaseEmoji baseEmoji, int i, int i2, String str, int i3) {
        Drawable drawable;
        UrlModel animateUrl;
        boolean z;
        if (remoteImageView == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emojiPanel_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        boolean z2 = true;
        if (detailEmoji != null && detailEmoji.getStickerType() == 23) {
            drawable = this.l;
        } else {
            drawable = this.k;
        }
        Emoji detailEmoji2 = baseEmoji.getDetailEmoji();
        LoadParams.Builder builder = new LoadParams.Builder(remoteImageView);
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZLLL = i;
        loadParams.LJ = i2;
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f081be6);
        LoadParams loadParams2 = builder.LIZIZ;
        loadParams2.LJIIIZ = numValueOf;
        loadParams2.LJIIJ = strRelease;
        loadParams2.LJIIZILJ = drawable;
        builder.LIZIZ(v2());
        if (detailEmoji2 != null) {
            animateUrl = detailEmoji2.getAnimateUrl();
        } else {
            animateUrl = null;
        }
        builder.LIZIZ.LIZIZ = animateUrl;
        if (detailEmoji2 != null && C1739600vGF.LJ(detailEmoji2)) {
            z = true;
        } else {
            z = false;
        }
        LoadParams loadParams3 = builder.LIZIZ;
        loadParams3.LJI = z;
        loadParams3.LJII = !this.d;
        if (this.a.getCallerType() != 0) {
            z2 = false;
        }
        builder.LIZIZ.LJIIJJI = z2;
        builder.LIZIZ.LJIIL = q2(baseEmoji);
        C1883600z0V.LIZLLL(builder.LIZ());
    }

    public final void l2(RemoteImageView remoteImageView, BaseEmoji baseEmoji, int i, int i2, String str, int i3) {
        boolean z;
        Priority priority;
        boolean z2;
        C1746130vQm c1746130vQmUserFrescoImCache;
        if (remoteImageView == null) {
            return;
        }
        Emoji detailEmoji = baseEmoji.getDetailEmoji();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emojiPanel_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        boolean z3 = false;
        if (detailEmoji != null && C1739600vGF.LJFF(detailEmoji)) {
            z = true;
        } else {
            z = false;
        }
        if (this.b.LJ) {
            priority = Priority.HIGH;
        } else {
            priority = Priority.LOW;
        }
        UrlModel staticUrl = null;
        if (AbEmojiFlashingBlackListSettings.LIZ(i3)) {
            LoadParams.Builder builder = new LoadParams.Builder(remoteImageView);
            if (z) {
                i = this.f9691m;
            }
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LIZLLL = i;
            if (z) {
                i2 = this.f9691m;
            }
            loadParams.LJ = i2;
            if (detailEmoji != null) {
                staticUrl = detailEmoji.getStaticUrl();
            }
            LoadParams loadParams2 = builder.LIZIZ;
            loadParams2.LIZIZ = staticUrl;
            loadParams2.LJIIJ = strRelease;
            loadParams2.LJIIZILJ = this.k;
            builder.LIZIZ(v2());
            builder.LIZIZ.LJIILIIL = priority;
            C1752580vbB c1752580vbBQ2 = q2(baseEmoji);
            LoadParams loadParams3 = builder.LIZIZ;
            loadParams3.LJIIL = c1752580vbBQ2;
            loadParams3.LJI = z;
            loadParams3.LJII = !this.d;
            if (this.a.getCallerType() == 0) {
                z3 = true;
            }
            builder.LIZIZ.LJIIJJI = z3;
            C1883600z0V.LIZLLL(builder.LIZ());
            return;
        }
        LoadParams.Builder builder2 = new LoadParams.Builder(remoteImageView);
        LoadParams loadParams4 = builder2.LIZIZ;
        loadParams4.LIZLLL = i;
        loadParams4.LJ = i2;
        IIMInternalService.Companion.getClass();
        IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
        if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null && c1746130vQmUserFrescoImCache.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        builder2.LIZIZ(z2);
        if (detailEmoji != null) {
            staticUrl = detailEmoji.getStaticUrl();
        }
        LoadParams loadParams5 = builder2.LIZIZ;
        loadParams5.LIZIZ = staticUrl;
        loadParams5.LJIIJ = strRelease;
        loadParams5.LJIILIIL = priority;
        builder2.LIZIZ.LJIIL = q2(baseEmoji);
        if (detailEmoji != null && C1739600vGF.LJFF(detailEmoji)) {
            z3 = true;
        }
        builder2.LIZIZ.LJI = z3;
        C1883590z0U.LIZIZ(builder2.LIZ());
    }

    public final void o2(RemoteImageView remoteImageView, BaseEmoji baseEmoji, String str, boolean z, int i, int i2, String str2, int i3) {
        C1746130vQm c1746130vQmUserFrescoImCache;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("emojiPanel_");
        sb2.append(str2);
        String strRelease2 = StringBuilderCache.release(sb2);
        boolean z2 = true;
        if (AbEmojiFlashingBlackListSettings.LIZ(i3)) {
            LoadParams.Builder builder = new LoadParams.Builder(remoteImageView);
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LIZJ = strRelease;
            loadParams.LIZLLL = i;
            loadParams.LJ = i2;
            loadParams.LJI = z;
            loadParams.LJII = this.d;
            loadParams.LJIIJ = strRelease2;
            loadParams.LJIIZILJ = this.k;
            builder.LIZIZ(v2());
            if (this.a.getCallerType() != 0) {
                z2 = false;
            }
            builder.LIZIZ.LJIIJJI = z2;
            builder.LIZIZ.LJIIL = q2(baseEmoji);
            C1883600z0V.LIZLLL(builder.LIZ());
            return;
        }
        LoadParams.Builder builder2 = new LoadParams.Builder(remoteImageView);
        LoadParams loadParams2 = builder2.LIZIZ;
        loadParams2.LIZJ = strRelease;
        loadParams2.LIZLLL = i;
        loadParams2.LJ = i2;
        loadParams2.LJI = z;
        loadParams2.LJIIJ = strRelease2;
        builder2.LIZIZ.LJIIL = q2(baseEmoji);
        IIMInternalService.Companion.getClass();
        IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
        if (imMainProxy == null || (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) == null || !c1746130vQmUserFrescoImCache.LIZ) {
            z2 = false;
        }
        builder2.LIZIZ(z2);
        C1883590z0U.LIZIZ(builder2.LIZ());
    }
}
