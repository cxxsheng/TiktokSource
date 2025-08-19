package com.ss.android.ugc.aweme.interaction.comment.mutual.widget;

import X.C114K;
import X.C21629519e6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes12.dex */
public final /* synthetic */ class CommentMutualDiggLayout$initView$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public CommentMutualDiggLayout$initView$2(Object obj) {
        super(1, obj, C114K.class, "onFoldStateChange", "onFoldStateChange(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        boolean z2;
        Object obj;
        String groupIdForMob;
        String str;
        C114K c114k = (C114K) this.receiver;
        Pair[] pairArr = new Pair[5];
        Aweme aweme = c114k.b;
        if (aweme != null && aweme.isStory()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str2 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_story", obj);
        pairArr[1] = TuplesKt.to("enter_from", c114k.a);
        if (!C21629519e6.LJJL(c114k.b)) {
            str2 = "0";
        }
        pairArr[2] = TuplesKt.to("is_new_story", str2);
        Aweme aweme2 = c114k.b;
        if (aweme2 != null) {
            groupIdForMob = aweme2.getGroupIdForMob();
        } else {
            groupIdForMob = null;
        }
        pairArr[3] = TuplesKt.to("group_id", groupIdForMob);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        pairArr[4] = TuplesKt.to("click_position", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_mutual_like_panel", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.interaction.comment.mutual.widget.CommentMutualDiggLayout", "com.ss.android.ugc.aweme.interaction.comment.mutual.widget.CommentMutualDiggLayout", "onFoldStateChange", "(Z)V", "0");
    }
}
