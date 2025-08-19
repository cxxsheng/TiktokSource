package com.ss.android.ugc.aweme.flowfeed.ui;

import O.O;
import X.C0XNL;
import X.C1B0H;
import X.C1HGI;
import X.C2249061Cth;
import android.app.Activity;
import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import defpackage.v2;
import java.util.List;

/* loaded from: classes15.dex */
public class CommentLikeListView extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public ViewGroup a;
    public DmtTextView b;
    public ViewGroup c;
    public final AvatarWithBorderView[] d;
    public List<User> e;
    public Aweme f;
    public String g;
    public String h;
    public String i;
    public a j;

    public interface a {
    }

    public interface b {
    }

    public int getLayoutId() {
        return R.layout.__res_0x7f0d1185;
    }

    public void setAuthorId(String str) {
        this.i = str;
    }

    public void setAwemeId(String str) {
        this.h = str;
    }

    public void setDiggCountCallback(a aVar) {
        this.j = aVar;
    }

    public void setEventType(String str) {
        this.g = str;
    }

    public final void LIZIZ(long j) {
        LIZ(this.e, j, this.f);
    }

    public class c extends ClickableSpan {
        public final b a;
        public final int b;

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(this.b);
            textPaint.setUnderlineText(false);
            textPaint.setFakeBoldText(true);
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View view) {
            b bVar;
            if (!NoDoubleClickUtils.isDoubleClick(view) && (bVar = this.a) != null) {
                com.ss.android.ugc.aweme.flowfeed.ui.a aVar = (com.ss.android.ugc.aweme.flowfeed.ui.a) bVar;
                CommentLikeListView commentLikeListView = aVar.LIZ;
                User user = aVar.LIZIZ;
                if (user.getUid() != null) {
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    Activity activity = (Activity) commentLikeListView.getContext();
                    C1B0H c1b0h = new C1B0H(O.C("aweme://user/profile/", user.getUid()));
                    c1b0h.LIZIZ("enter_from", "homepage_follow");
                    c1b0h.LIZIZ("sec_user_id", user.getSecUid());
                    c2249061Cth.LJI(activity, c1b0h.LIZJ());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("group_id", commentLikeListView.h);
                    eventMapBuilderNewBuilder.appendParam("enter_from", commentLikeListView.g);
                    eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                    eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
                    eventMapBuilderNewBuilder.appendParam("author_id", commentLikeListView.i);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_like_name");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.ui.CommentLikeListView", "com.ss.android.ugc.aweme.flowfeed.ui.CommentLikeListView", "lambda$bind$0", "(Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/view/View;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                }
            }
        }

        public c(User user, com.ss.android.ugc.aweme.flowfeed.ui.a aVar, int i) {
            this.a = aVar;
            this.b = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.ui.CommentLikeListView", "com_ss_android_ugc_aweme_flowfeed_ui_CommentLikeListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommentLikeListView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        this.d = new AvatarWithBorderView[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.orv), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.orw), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.orx)};
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, true);
        new CommentLikeListView_ViewBinding(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.b.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Transparent));
    }

    public final void LIZ(List<User> list, long j, Aweme aweme) {
        int size;
        int i;
        String str;
        int i2;
        this.e = list;
        this.f = aweme;
        for (AvatarWithBorderView avatarWithBorderView : this.d) {
            avatarWithBorderView.setBorderColor(R.color.ConstTextInverse);
        }
        a aVar = this.j;
        if (aVar != null) {
            View view = ((e) aVar).LIZ.f;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
        if (j <= 0) {
            setVisibility(8);
            return;
        }
        if (getVisibility() == 8) {
            setVisibility(0);
        }
        StringBuilder sb = new StringBuilder();
        if (CollectionUtils.isEmpty(list)) {
            int i3 = 0;
            do {
                this.d[i3].setVisibility(8);
                i3++;
            } while (i3 < 3);
            sb.append(getContext().getString(R.string.__res_0x7f113183, C1HGI.LIZ(j)));
            this.b.setText(sb.toString());
            return;
        }
        if (list.size() < j) {
            sb.append(" ");
            sb.append(getContext().getString(R.string.__res_0x7f113184, C1HGI.LIZ(j)));
        } else {
            sb.append(" ");
            sb.append(getContext().getString(R.string.__res_0x7f113182));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (list.size() > 3) {
            size = 3;
        } else {
            size = list.size();
        }
        int i4 = 0;
        do {
            if (i4 < size) {
                this.d[i4].setVisibility(0);
                FrescoHelper.LJIIJJI(list.get(i4).getAvatarThumb(), this.d[i4]);
            } else {
                this.d[i4].setVisibility(8);
            }
            i4++;
        } while (i4 < 3);
        TextPaint paint = this.b.getPaint();
        int paddingLeft = this.b.getPaddingLeft();
        int paddingRight = this.b.getPaddingRight();
        float fMeasureText = paint.measureText(sb.toString()) + (paint.getTextSize() * 3.0f);
        int screenWidth = (int) ((((UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 56)) - paddingLeft) - paddingRight) - fMeasureText);
        StringBuilder sb2 = new StringBuilder();
        for (int i5 = 0; i5 < size; i5++) {
            sb2.append(UserNameUtils.LIZ(list.get(i5)));
            if (i5 < size - 1) {
                str = "、";
            } else {
                str = "";
            }
            sb2.append(str);
        }
        String string = sb2.toString();
        float f = screenWidth;
        StaticLayout staticLayout = new StaticLayout(string, paint, (int) (fMeasureText + f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        final int[] iArr = {-1};
        if (staticLayout.getLineCount() >= 2) {
            final int lineStart = staticLayout.getLineStart(1);
            i = -1;
            TextUtils.ellipsize(string.subSequence(lineStart, string.length()), paint, f, TextUtils.TruncateAt.END, false, new TextUtils.EllipsizeCallback() { // from class: com.ss.android.ugc.aweme.flowfeed.ui.b
                @Override // android.text.TextUtils.EllipsizeCallback
                public final void ellipsized(int i6, int i7) {
                    int[] iArr2 = iArr;
                    int i8 = lineStart;
                    if (i7 - i6 <= 0) {
                        iArr2[0] = -1;
                    } else {
                        iArr2[0] = i8 + i6;
                    }
                }
            });
        } else {
            i = -1;
        }
        int i6 = iArr[0];
        if (i6 != i) {
            spannableStringBuilder.append(sb2.subSequence(0, i6)).append((CharSequence) "...");
        } else {
            spannableStringBuilder.append((CharSequence) sb2.toString());
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < size) {
            User user = list.get(i7);
            int length = UserNameUtils.LIZ(user).length() + i8 + 2;
            if (length > spannableStringBuilder.length()) {
                length = spannableStringBuilder.length();
            }
            spannableStringBuilder.setSpan(new c(user, new com.ss.android.ugc.aweme.flowfeed.ui.a(this, user), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060095)), i8, length, 17);
            i7++;
            i8 = length;
        }
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextSecondary));
        int length2 = spannableStringBuilder.toString().length();
        spannableStringBuilder.append((CharSequence) sb);
        spannableStringBuilder.setSpan(foregroundColorSpan, length2, spannableStringBuilder.toString().length(), 33);
        if (size >= 1) {
            spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard((int) UIUtils.dip2Px(getContext(), ((size - 1) * 12) + 24), 0), 0, spannableStringBuilder.length(), 17);
        }
        this.b.setText(spannableStringBuilder);
        this.b.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
