package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojianimation;

import X.C05I4;
import X.C1435805cv;
import X.C1715920ue3;
import X.C1731200v2h;
import X.C1736770vBg;
import X.C1900090zR6;
import X.C194978119x;
import X.C2234501CQz;
import X.C555440Ljf;
import X.C962190b2M;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojianimation.TextBigEmojiAnimationCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TextBigEmojiAnimationCellUI extends AbsCellUI<TextBigEmojiAnimationState> {
    public final Lazy animationViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 449));
    public int emojiCount;
    public List<C1731200v2h> emojiPairList;
    public ConstraintLayout smallEmojiList;
    public TextContent textContent;
    public IMMsgTextView textView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final C1715920ue3 getAnimationViewModel() {
        return (C1715920ue3) this.animationViewModel$delegate.getValue();
    }

    private final void fixAnimationClip() {
        ViewGroup viewGroup;
        View itemView = getItemView();
        ViewParent parent = null;
        if (itemView instanceof ViewGroup) {
            viewGroup = (ViewGroup) itemView;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setClipToPadding(false);
            viewGroup.setClipChildren(false);
        }
        ConstraintLayout constraintLayout = this.smallEmojiList;
        if (constraintLayout != null) {
            parent = constraintLayout.getParent();
        }
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) parent;
            while (viewGroup2 != null && !Intrinsics.areEqual(viewGroup2, getItemView())) {
                viewGroup2.setClipToPadding(false);
                viewGroup2.setClipChildren(false);
                ViewParent parent2 = viewGroup2.getParent();
                if (parent2 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) parent2;
                } else {
                    return;
                }
            }
        }
    }

    private final void reveal() {
        TextBigEmojiAnimationState mState;
        Message message;
        IMMsgTextView iMMsgTextView;
        ViewGroup.LayoutParams layoutParams;
        List<C1731200v2h> list = this.emojiPairList;
        if (list != null) {
            for (C1731200v2h c1731200v2h : list) {
                RemoteImageView remoteImageView = c1731200v2h.LIZIZ;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(8);
                }
                RemoteImageView remoteImageView2 = c1731200v2h.LIZ;
                if (remoteImageView2 != null) {
                    remoteImageView2.setVisibility(8);
                }
            }
        }
        IMMsgTextView iMMsgTextView2 = this.textView;
        if (iMMsgTextView2 != null) {
            iMMsgTextView2.setVisibility(0);
        }
        TextContent textContent = this.textContent;
        if (textContent != null) {
            ConstraintLayout constraintLayout = this.smallEmojiList;
            if (constraintLayout != null && (layoutParams = constraintLayout.getLayoutParams()) != null) {
                layoutParams.width = -2;
                ConstraintLayout constraintLayout2 = this.smallEmojiList;
                if (constraintLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
                }
            }
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (mState = getMState()) != null && (message = mState.getMessage()) != null && (iMMsgTextView = this.textView) != null) {
                IMMsgTextViewKt.LJII(iMMsgTextView, message, textContent, cellInteractLIZ.K, false, cellInteractLIZ.LJJJJJL(), null, null, 104);
            }
            C1435805cv.LIZIZ(getMHolderContext().getContentView(), textContent.getText());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        List<C1731200v2h> list = this.emojiPairList;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1731200v2h c1731200v2h = (C1731200v2h) obj;
                if (i < this.emojiCount) {
                    RemoteImageView remoteImageView = c1731200v2h.LIZ;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                } else {
                    RemoteImageView remoteImageView2 = c1731200v2h.LIZ;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(8);
                    }
                }
                RemoteImageView remoteImageView3 = c1731200v2h.LIZIZ;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(8);
                }
                RemoteImageView remoteImageView4 = c1731200v2h.LIZIZ;
                if (remoteImageView4 != null) {
                    remoteImageView4.setController(null);
                }
                RemoteImageView remoteImageView5 = c1731200v2h.LIZIZ;
                if (remoteImageView5 != null) {
                    remoteImageView5.setTag(null);
                }
                i = i2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ArrayList arrayList = new ArrayList();
        this.emojiPairList = arrayList;
        arrayList.add(new C1731200v2h((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.yz4), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ylq)));
        List<C1731200v2h> list = this.emojiPairList;
        if (list != null) {
            list.add(new C1731200v2h((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.yz5), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ylr)));
        }
        List<C1731200v2h> list2 = this.emojiPairList;
        if (list2 != null) {
            list2.add(new C1731200v2h((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.yz6), (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.yls)));
        }
        this.smallEmojiList = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ylt);
        this.textView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.content_layout);
        fixAnimationClip();
    }

    private final boolean isPathValid(String str, boolean z) {
        if (str == null) {
            return false;
        }
        if (z) {
            if (str.length() <= 0 || !new File(str).exists()) {
                return false;
            }
        } else if (str.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19e4, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextBigEmojiAnimationState) c05i4, i, (List<? extends Object>) list);
    }

    private final boolean isPlaying(View view, String str, Message message) {
        Object tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(message.getUuid());
        String strRelease = StringBuilderCache.release(sb);
        if (view != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        return Intrinsics.areEqual(strRelease, tag);
    }

    public void onBindState(TextBigEmojiAnimationState state, int i, List<? extends Object> payloads) {
        String text;
        String str;
        boolean z;
        String strLIZ;
        Long lValueOf;
        Long lValueOf2;
        boolean zIsPlaying;
        Message message;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Message message2;
        C1715920ue3 animationViewModel;
        Boolean boolValueOf;
        Map<String, String> localExt;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.textContent = state.getContent();
        Context context = getItemView().getContext();
        TextContent textContent = this.textContent;
        if (textContent != null) {
            text = textContent.getText();
        } else {
            text = null;
        }
        C962190b2M c962190b2MLIZ = C194978119x.LIZ(3, context, text);
        if (c962190b2MLIZ != null) {
            int i2 = c962190b2MLIZ.LIZ;
            String str2 = c962190b2MLIZ.LIZIZ;
            Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(getItemView().getContext(), str2);
            if (i2 > 0 && realDrawable != null) {
                Context context2 = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iLIZJ = DuxUnitExtensionKt.LIZJ(context2, 49);
                if ((realDrawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) realDrawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                    Intrinsics.checkNotNullExpressionValue(getItemView().getContext(), "getContext(...)");
                    iLIZJ = (int) (DuxUnitExtensionKt.LIZJ(r0, 49) * (bitmap.getWidth() / bitmap.getHeight()));
                }
                Message message3 = state.getMessage();
                if (message3 != null && (localExt = message3.getLocalExt()) != null) {
                    str = localExt.get("is_animate_done");
                } else {
                    str = null;
                }
                if ((!Intrinsics.areEqual(str, ProfileManager.VERSION)) && (message2 = state.getMessage()) != null && (animationViewModel = getAnimationViewModel()) != null && (boolValueOf = Boolean.valueOf(animationViewModel.Yk1(message2))) != null && boolValueOf.booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                ConstraintLayout constraintLayout = this.smallEmojiList;
                if (constraintLayout != null && (layoutParams2 = constraintLayout.getLayoutParams()) != null) {
                    layoutParams2.width = i2 * iLIZJ;
                    ConstraintLayout constraintLayout2 = this.smallEmojiList;
                    if (constraintLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
                    }
                }
                this.emojiCount = i2;
                boolean zLIZ = true ^ ImAnimateEmojiDiskOpt.LIZ();
                if (zLIZ) {
                    strLIZ = EmojiServiceProxy.get().getSmartAdapter().LJFF(str2);
                } else {
                    strLIZ = EmojiServiceProxy.get().getSmartAdapter().LIZ(str2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("msgId=");
                Message message4 = state.getMessage();
                if (message4 != null) {
                    lValueOf = Long.valueOf(message4.getMsgId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(", index=");
                Message message5 = state.getMessage();
                if (message5 != null) {
                    lValueOf2 = Long.valueOf(message5.getIndex());
                } else {
                    lValueOf2 = null;
                }
                sb.append(lValueOf2);
                sb.append(", needAnimate=");
                sb.append(z);
                sb.append(", path=");
                sb.append(strLIZ);
                sb.append(", isExists=");
                sb.append(C1900090zR6.LIZ(strLIZ));
                IMLog.LIZ(StringBuilderCache.release(sb));
                List<C1731200v2h> list = this.emojiPairList;
                if (list != null) {
                    int i3 = 0;
                    for (Object obj : list) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1731200v2h c1731200v2h = (C1731200v2h) obj;
                        RemoteImageView remoteImageView = c1731200v2h.LIZ;
                        if (remoteImageView != null && (layoutParams = remoteImageView.getLayoutParams()) != null) {
                            layoutParams.width = iLIZJ;
                            RemoteImageView remoteImageView2 = c1731200v2h.LIZ;
                            if (remoteImageView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams);
                            }
                        }
                        if (i3 < i2) {
                            RemoteImageView remoteImageView3 = c1731200v2h.LIZ;
                            if (remoteImageView3 != null) {
                                remoteImageView3.setVisibility(4);
                            }
                            RemoteImageView remoteImageView4 = c1731200v2h.LIZ;
                            if (remoteImageView4 != null && (hierarchy2 = remoteImageView4.getHierarchy()) != null) {
                                hierarchy2.setPlaceholderImage(realDrawable);
                            }
                            RemoteImageView remoteImageView5 = c1731200v2h.LIZIZ;
                            if (remoteImageView5 != null) {
                                remoteImageView5.setVisibility(0);
                            }
                            RemoteImageView remoteImageView6 = c1731200v2h.LIZIZ;
                            if (remoteImageView6 != null && (hierarchy = remoteImageView6.getHierarchy()) != null) {
                                hierarchy.setFadeDuration(0);
                            }
                            Message message6 = state.getMessage();
                            if (message6 != null) {
                                zIsPlaying = isPlaying(c1731200v2h.LIZIZ, strLIZ, message6);
                            } else {
                                zIsPlaying = false;
                            }
                            if ((z || zIsPlaying) && isPathValid(strLIZ, zLIZ)) {
                                if (z && (message = state.getMessage()) != null) {
                                    bindAnimation(c1731200v2h, strLIZ, message, zLIZ);
                                }
                            } else {
                                RemoteImageView remoteImageView7 = c1731200v2h.LIZ;
                                if (remoteImageView7 != null) {
                                    remoteImageView7.setVisibility(0);
                                }
                                RemoteImageView remoteImageView8 = c1731200v2h.LIZIZ;
                                if (remoteImageView8 != null) {
                                    remoteImageView8.setVisibility(8);
                                }
                                RemoteImageView remoteImageView9 = c1731200v2h.LIZIZ;
                                if (remoteImageView9 != null) {
                                    remoteImageView9.setController(null);
                                }
                                RemoteImageView remoteImageView10 = c1731200v2h.LIZIZ;
                                if (remoteImageView10 != null) {
                                    remoteImageView10.setTag(null);
                                }
                            }
                        } else {
                            RemoteImageView remoteImageView11 = c1731200v2h.LIZIZ;
                            if (remoteImageView11 != null) {
                                remoteImageView11.setTag(null);
                            }
                            RemoteImageView remoteImageView12 = c1731200v2h.LIZIZ;
                            if (remoteImageView12 != null) {
                                remoteImageView12.setVisibility(8);
                            }
                            RemoteImageView remoteImageView13 = c1731200v2h.LIZ;
                            if (remoteImageView13 != null) {
                                remoteImageView13.setVisibility(8);
                            }
                        }
                        i3 = i4;
                    }
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            } else {
                this.emojiCount = 0;
                reveal();
                return;
            }
        }
        reveal();
    }

    private final void bindAnimation(C1731200v2h c1731200v2h, String str, final Message message, boolean z) {
        final RemoteImageView remoteImageView = c1731200v2h.LIZIZ;
        if (remoteImageView == null) {
            return;
        }
        final RemoteImageView remoteImageView2 = c1731200v2h.LIZ;
        if (str != null && isPathValid(str, z)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(message.getUuid());
            String strRelease = StringBuilderCache.release(sb);
            if (Intrinsics.areEqual(strRelease, remoteImageView.getTag())) {
                return;
            }
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file://");
                sb2.append(str);
                str = StringBuilderCache.release(sb2);
            }
            remoteImageView.setTag(strRelease);
            BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0v2c
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str2, Throwable th) {
                    super.onFailure(str2, th);
                    remoteImageView.setController(null);
                    remoteImageView.setTag(null);
                    remoteImageView.setVisibility(8);
                    RemoteImageView remoteImageView3 = remoteImageView2;
                    if (remoteImageView3 != null) {
                        remoteImageView3.setVisibility(0);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    int iZk1;
                    super.onFinalImageSet(str2, obj, animatable);
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        TextBigEmojiAnimationCellUI textBigEmojiAnimationCellUI = this.LIZ;
                        Message message2 = message;
                        RemoteImageView remoteImageView3 = remoteImageView;
                        RemoteImageView remoteImageView4 = remoteImageView2;
                        C1715920ue3 animationViewModel = textBigEmojiAnimationCellUI.getAnimationViewModel();
                        if (animationViewModel != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - animationViewModel.d <= 5000 && animationViewModel.e == 0) {
                                animationViewModel.e = jCurrentTimeMillis;
                            }
                        }
                        C1715920ue3 animationViewModel2 = textBigEmojiAnimationCellUI.getAnimationViewModel();
                        if (animationViewModel2 != null && (iZk1 = animationViewModel2.Zk1(animatedDrawable2, message2)) >= 0) {
                            if (iZk1 == 0) {
                                C1737950vDa.LJIILIIL++;
                                animatedDrawable2.start();
                                if (remoteImageView4 != null) {
                                    remoteImageView4.setVisibility(4);
                                }
                            } else {
                                C1737950vDa.LJIILIIL++;
                                animatedDrawable2.start();
                                animatedDrawable2.jumpToFrame(iZk1);
                                if (remoteImageView4 != null) {
                                    remoteImageView4.setVisibility(4);
                                }
                            }
                            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0v2e
                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                    C1737950vDa.LJIILIIL--;
                                }
                            });
                            return;
                        }
                        remoteImageView3.setController(null);
                        remoteImageView3.setTag(null);
                        remoteImageView3.setVisibility(8);
                        if (remoteImageView4 == null) {
                            return;
                        }
                        remoteImageView4.setVisibility(0);
                    }
                }
            };
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.LIZLLL = str;
            c555440Ljf.LIZ("small_animate_emoji");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf.LIZ.setFrescoDisplayListener(baseControllerListener);
            c555440Ljf.LIZ.setAutoPlayAnimations(false);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("加载动画: ");
            sb3.append(message.getMsgId());
            sb3.append(", url: ");
            sb3.append(str);
            IMLog.i(StringBuilderCache.release(sb3));
            ImFrescoHelper.loadFresco(frescoLoadParams);
            if (message.getLocalExt().get("is_animate_done") == null) {
                message.addLocalExt("is_animate_done", ProfileManager.VERSION);
                C1736770vBg.LJJII(message);
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("isLocalFile: ");
        sb4.append(z);
        sb4.append(", 资源无效");
        IMLog.i(StringBuilderCache.release(sb4));
        remoteImageView.setVisibility(8);
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(0);
        }
    }
}
