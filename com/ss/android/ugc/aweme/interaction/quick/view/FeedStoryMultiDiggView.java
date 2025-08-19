package com.ss.android.ugc.aweme.interaction.quick.view;

import X.C0XNL;
import X.C19452010wl;
import X.C2227308hI;
import X.C2267308nk;
import X.C2267408nl;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.CustomLineHeightSpan;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.FriendInteractionDiggStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class FeedStoryMultiDiggView extends LinearLayout {
    public static final /* synthetic */ int h = 0;
    public final List<FriendInteractionDiggStruct> a;
    public VideoItemParams b;
    public LinearLayout c;
    public TextView d;
    public final int e;
    public final Lazy f;
    public final Lazy g;

    public final List<FriendInteractionDiggStruct> getDiggList() {
        return this.a;
    }

    public final CommentService getCommentService() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommentService) value;
    }

    public final ICommonFeedService getCommonFeedService() {
        return (ICommonFeedService) this.g.getValue();
    }

    private final void setCustomText(CharSequence charSequence) {
        int textSize;
        SpannableStringBuilder spannableStringBuilder;
        if (charSequence == null) {
            return;
        }
        TextView textView = this.d;
        if (textView != null) {
            textSize = (int) textView.getTextSize();
        } else {
            textSize = 0;
        }
        if (charSequence instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
            spannableStringBuilder.setSpan(new CustomLineHeightSpan(textSize), 0, spannableStringBuilder.length(), 33);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
            spannableStringBuilder2.setSpan(new CustomLineHeightSpan(textSize), 0, charSequence.length(), 33);
            spannableStringBuilder = spannableStringBuilder2;
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setText(spannableStringBuilder);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.q.v.FeedStoryMultiDiggView", "com_ss_android_ugc_aweme_interaction_quick_view_FeedStoryMultiDiggView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStoryMultiDiggView(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.e = 3;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(634));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(368));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d105f, this, true);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar_container);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n6b);
        this.d = textView;
        if (textView != null) {
            textView.setShadowLayer(2.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
        }
    }

    public final SmartImageView LIZIZ(FriendInteractionDiggStruct friendInteractionDiggStruct) {
        SmartImageView smartImageView = new SmartImageView(getContext());
        float f = 24;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(friendInteractionDiggStruct.avatar));
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView.getContext(), R.color.__res_0x7f06008e);
        builderNewBuilder.LIZIZ = 0.5f;
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        return smartImageView;
    }

    public final void LIZJ(FriendInteractionDiggStruct friendInteractionDiggStruct) {
        SmartImageView smartImageViewLIZIZ = LIZIZ(friendInteractionDiggStruct);
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.addView(smartImageViewLIZIZ);
        }
        smartImageViewLIZIZ.setScaleX(0.17f);
        smartImageViewLIZIZ.setScaleY(0.17f);
        smartImageViewLIZIZ.setAlpha(0.0f);
        smartImageViewLIZIZ.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.02f, 1.0f)).setDuration(300L).start();
    }

    public final void LJ(boolean z) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        float width;
        int childCount;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        User curUser = AccountProxyService.userService().getCurUser();
        final FriendInteractionDiggStruct friendInteractionDiggStruct = new FriendInteractionDiggStruct();
        friendInteractionDiggStruct.userId = curUser.getUid();
        friendInteractionDiggStruct.nickname = curUser.getNickname();
        Intrinsics.checkNotNull(curUser);
        friendInteractionDiggStruct.remarkName = UserNameUtils.LIZLLL(curUser);
        friendInteractionDiggStruct.secUid = curUser.getSecUid();
        friendInteractionDiggStruct.avatar = curUser.getAvatarThumb();
        if (z) {
            List<FriendInteractionDiggStruct> list = this.a;
            char c = 1;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<FriendInteractionDiggStruct> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().userId, curUser.getUid())) {
                        return;
                    }
                }
            }
            ((ArrayList) this.a).add(friendInteractionDiggStruct);
            if (((ArrayList) this.a).size() > this.e) {
                LinearLayout linearLayout = this.c;
                if (linearLayout != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                }
                float f = 0.0f;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth();
                } else {
                    width = 0.0f;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(100L);
                float f2 = -width;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "translationX", 0.0f, f2);
                objectAnimatorOfFloat2.setDuration(100L);
                ArrayList arrayList = new ArrayList();
                LinearLayout linearLayout2 = this.c;
                if (linearLayout2 != null) {
                    childCount = linearLayout2.getChildCount();
                } else {
                    childCount = 3;
                }
                int i = 1;
                while (i < childCount) {
                    LinearLayout linearLayout3 = this.c;
                    if (linearLayout3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout3, i);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = null;
                    }
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[c] = f2;
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "translationX", fArr);
                    objectAnimatorOfFloat3.setDuration(100L);
                    Intrinsics.checkNotNull(objectAnimatorOfFloat3);
                    arrayList.add(objectAnimatorOfFloat3);
                    i++;
                    f = 0.0f;
                    c = 1;
                }
                AnimatorSet animatorSet = new AnimatorSet();
                SpreadBuilder spreadBuilder = new SpreadBuilder(3);
                spreadBuilder.add(objectAnimatorOfFloat);
                spreadBuilder.add(objectAnimatorOfFloat2);
                spreadBuilder.addSpread(arrayList.toArray(new Animator[0]));
                animatorSet.playTogether((Animator[]) spreadBuilder.toArray(new Animator[spreadBuilder.size()]));
                animatorSet.start();
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.08nn
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        int childCount2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LinearLayout linearLayout4 = this.a.c;
                        if (linearLayout4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        }
                        LinearLayout linearLayout5 = this.a.c;
                        if (linearLayout5 != null) {
                            childCount2 = linearLayout5.getChildCount();
                        } else {
                            childCount2 = 3;
                        }
                        for (int i2 = 0; i2 < childCount2; i2++) {
                            LinearLayout linearLayout6 = this.a.c;
                            if (linearLayout6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout6, i2)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.setTranslationX(0.0f);
                            }
                        }
                        this.a.LIZJ(friendInteractionDiggStruct);
                    }
                });
            } else {
                LIZJ(friendInteractionDiggStruct);
            }
            LIZ(true, false);
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.a, (Function1) new ALambdaS888S0100000_4(curUser, 305));
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.08no
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF(false, false);
            }
        }, 300L);
    }

    public final void LJFF(boolean z, boolean z2) {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        Iterator it = CollectionsKt___CollectionsKt.takeLast(this.a, this.e).iterator();
        while (it.hasNext()) {
            SmartImageView smartImageViewLIZIZ = LIZIZ((FriendInteractionDiggStruct) it.next());
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 != null) {
                linearLayout2.addView(smartImageViewLIZIZ);
            }
        }
        LIZ(z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(VideoItemParams videoItemParams, List<FriendInteractionDiggStruct> newAvatars) {
        String eventType;
        Object next;
        boolean z;
        Aweme aweme;
        String aid;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(newAvatars, "newAvatars");
        this.b = videoItemParams;
        ((ArrayList) this.a).clear();
        List<FriendInteractionDiggStruct> list = this.a;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Iterator<T> it = newAvatars.iterator();
        while (true) {
            eventType = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((FriendInteractionDiggStruct) next).userId, curUserId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        int pageType = 0;
        if (next != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : newAvatars) {
                if (!Intrinsics.areEqual(((FriendInteractionDiggStruct) obj).userId, curUserId)) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            newAvatars = CollectionsKt__CollectionsKt.mutableListOf(next);
            newAvatars.addAll(mutableList);
        }
        ((ArrayList) list).addAll(CollectionsKt___CollectionsKt.reversed(newAvatars));
        List<FriendInteractionDiggStruct> list2 = this.a;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z = false;
        } else {
            Iterator<FriendInteractionDiggStruct> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(it2.next().userId, AccountProxyService.userService().getCurUserId())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        LJFF(z, true);
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParams3 = this.b;
        if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        VideoItemParams videoItemParams4 = this.b;
        if (videoItemParams4 != null) {
            eventType = videoItemParams4.getEventType();
        }
        VideoItemParams videoItemParams5 = this.b;
        if (videoItemParams5 != null) {
            pageType = videoItemParams5.getPageType();
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, eventType, pageType, CommentListScene.CHANNEL);
        videoCommentPageParam.setLocatePageType(1);
        videoCommentPageParam.setEnterMethod("click_interaction_tag");
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS227S0300000_4(this, aweme, videoCommentPageParam, 22));
    }

    public final void LIZ(boolean z, boolean z2) {
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int diggCount;
        String strLIZLLL;
        String strRelease;
        String strRelease2;
        Aweme aweme;
        AwemeStatistics statistics;
        if ((!((ArrayList) this.a).isEmpty()) && (textView = this.d) != null) {
            String strRelease3 = "";
            if (!((ArrayList) this.a).isEmpty()) {
                String str = ((FriendInteractionDiggStruct) CollectionsKt___CollectionsKt.last((List) this.a)).remarkName;
                if ((str != null && !StringsKt__StringsKt.isBlank(str)) || (str = ((FriendInteractionDiggStruct) CollectionsKt___CollectionsKt.last((List) this.a)).nickname) != null) {
                    strRelease3 = str;
                }
                VideoItemParams videoItemParams = this.b;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (statistics = aweme.getStatistics()) != null) {
                    diggCount = (int) statistics.getDiggCount();
                } else {
                    diggCount = 0;
                }
                if (!z2) {
                    if (z) {
                        diggCount++;
                    } else {
                        diggCount--;
                    }
                }
                C2267308nk c2267308nkLIZ = C2267408nl.LIZ();
                if (c2267308nkLIZ == null || (strLIZLLL = c2267308nkLIZ.LIZLLL()) == null) {
                    strLIZLLL = "等 %s 个朋友";
                }
                int iMax = Math.max(diggCount, ((ArrayList) this.a).size());
                String strValueOf = String.valueOf(iMax);
                if (iMax > 99) {
                    strValueOf = "99+";
                }
                if (strRelease3.length() > 12) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = strRelease3.substring(0, 12);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = strRelease3;
                }
                if (((ArrayList) this.a).size() == 1) {
                    strRelease3 = strRelease;
                } else {
                    if (strRelease3.length() > 8) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        String strSubstring2 = strRelease3.substring(0, 8);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb2.append(strSubstring2);
                        sb2.append("...");
                        strRelease2 = StringBuilderCache.release(sb2);
                    } else {
                        strRelease2 = strRelease3;
                    }
                    if (C19452010wl.LIZIZ.LIZIZ().LIZ()) {
                        if (strRelease3.length() > 6) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            String strSubstring3 = strRelease3.substring(0, 6);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            sb3.append(strSubstring3);
                            sb3.append("...");
                            strRelease3 = StringBuilderCache.release(sb3);
                        }
                        strRelease2 = strRelease3;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease2);
                    sb4.append(' ');
                    String str2 = String.format(strLIZLLL, Arrays.copyOf(new Object[]{strValueOf}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    sb4.append(str2);
                    strRelease3 = StringBuilderCache.release(sb4);
                }
            }
            setCustomText(strRelease3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(iRoundToInt);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            }
        }
    }
}
