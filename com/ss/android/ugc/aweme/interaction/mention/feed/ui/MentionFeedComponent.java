package com.ss.android.ugc.aweme.interaction.mention.feed.ui;

import X.C1020003s3;
import X.C1051100dLl;
import X.C1072840dup;
import X.C1072910duw;
import X.C1072950dv0;
import X.C1079880e6B;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.interaction.mention.feed.util.MentionFeedCommentManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class MentionFeedComponent extends AbsFeedComponent {
    public final IDetailFeedContext<FeedParam> j;
    public boolean k;
    public final C1072910duw l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10949m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MentionFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        EventBusWrapper.post(new Object() { // from class: X.0dur
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        this.l.b.postValue(Integer.valueOf(i));
    }

    @Subscribe
    public final void onMediaMessageEvent(C1072840dup event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.l.Zk1(null, event.LIZ, event.LIZIZ, true, event.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Intent intent;
        Intent intent2;
        String stringExtra2;
        Intent intent3;
        super.onCreate(bundle);
        C1072910duw c1072910duw = this.l;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        String str = "";
        if (fragmentActivityLJJLIIJ == null || (intent3 = fragmentActivityLJJLIIJ.getIntent()) == null || (stringExtra = intent3.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        FragmentActivity fragmentActivityLJJLIIJ2 = LJJLIIJ();
        if (fragmentActivityLJJLIIJ2 != null && (intent2 = fragmentActivityLJJLIIJ2.getIntent()) != null && (stringExtra2 = intent2.getStringExtra("mention_play_method")) != null) {
            str = stringExtra2;
        }
        FragmentActivity fragmentActivityLJJLIIJ3 = LJJLIIJ();
        int intExtra = 2;
        if (fragmentActivityLJJLIIJ3 != null && (intent = fragmentActivityLJJLIIJ3.getIntent()) != null) {
            intExtra = intent.getIntExtra("mention_feed_entrance_type", 2);
        }
        C1072950dv0 c1072950dv0 = new C1072950dv0(stringExtra, str, intExtra);
        c1072910duw.getClass();
        c1072910duw.j = c1072950dv0;
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        Object[] objArr;
        Object obj;
        String str;
        Object obj2;
        Comment comment;
        Aweme aweme;
        String authorUid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 3) {
            DmtToast.makeNeutralToast(this.a.getActivityP(), R.string.__res_0x7f11bbe9, 0).show();
            C1072910duw c1072910duw = this.l;
            c1072910duw.getClass();
            if (event.LIZ == 3) {
                Object obj3 = event.LIZIZ;
                String replyToUserId = null;
                if ((obj3 instanceof Object[]) && (objArr = (Object[]) obj3) != null && objArr.length >= 2) {
                    if (objArr != null) {
                        obj = objArr[0];
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    if (objArr != null) {
                        obj2 = objArr[1];
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof Comment) {
                        comment = (Comment) obj2;
                    } else {
                        comment = null;
                    }
                    if (comment != null) {
                        replyToUserId = comment.getReplyToUserId();
                    }
                    if (C1020003s3.LIZIZ(replyToUserId) ? !((aweme = (Aweme) ((LinkedHashMap) c1072910duw.e).get(str)) == null || (authorUid = aweme.getAuthorUid()) == null) : !(comment == null || (authorUid = comment.getReplyToUserId()) == null)) {
                        str2 = authorUid;
                    }
                    c1072910duw.Zk1(null, str, str2, false, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x032f  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r24) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedComponent.onPageSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        MentionFeedCommentManager mentionFeedCommentManager = this.l.f;
        InterfaceC1659530tB6 feedContext = this.a;
        mentionFeedCommentManager.getClass();
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        mentionFeedCommentManager.LIZ = feedContext;
        C1079880e6B c1079880e6B = this.l.g;
        InterfaceC1659530tB6 feedContext2 = this.a;
        c1079880e6B.getClass();
        Intrinsics.checkNotNullParameter(feedContext2, "feedContext");
        c1079880e6B.LIZ = feedContext2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionFeedComponent(InterfaceC1659530tB6 feedContext, IDetailFeedContext<FeedParam> detailFeedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.j = detailFeedContext;
        Activity activityP = feedContext.getActivityP();
        Intrinsics.checkNotNull(activityP, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.l = (C1072910duw) ViewModelProviders.of((FragmentActivity) activityP).get(C1072910duw.class);
        this.f10949m = true;
    }
}
