package com.ss.android.ugc.aweme.search.spi;

import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeedStatusMonitorComponent extends AbsFeedComponent {
    public Aweme j;
    public int k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void VL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedStatusMonitorComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onAttach(Activity activity, Fragment fragment) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDetach() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onContentPrepared() {
        super.onContentPrepared();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        LJJZ(4);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedStatusMonitorComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (this.j == null) {
            this.j = getCurrentAweme();
            this.k = i;
        }
        LJJZ(5);
    }

    public final void LJJZ(int i) {
        String aid;
        String desc;
        String nickname;
        String desc2;
        User author;
        String nickname2;
        User author2;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_source", i);
            Aweme currentAweme = getCurrentAweme();
            String str = "";
            if (currentAweme == null || (aid = currentAweme.getAid()) == null) {
                aid = "";
            }
            jSONObject.put("aweme_id", aid);
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 == null || (desc = currentAweme2.getDesc()) == null) {
                desc = "";
            }
            jSONObject.put("aweme_desc", desc);
            Aweme currentAweme3 = getCurrentAweme();
            if (currentAweme3 == null || (author2 = currentAweme3.getAuthor()) == null || (nickname = author2.getNickname()) == null) {
                nickname = "";
            }
            jSONObject.put("aweme_nickname", nickname);
            jSONObject.put("aweme_position", LJJLIL());
            Aweme aweme = this.j;
            if (aweme != null) {
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                jSONObject.put("init_aweme_id", aid2);
                Aweme aweme2 = this.j;
                if (aweme2 == null || (desc2 = aweme2.getDesc()) == null) {
                    desc2 = "";
                }
                jSONObject.put("init_aweme_desc", desc2);
                Aweme aweme3 = this.j;
                if (aweme3 != null && (author = aweme3.getAuthor()) != null && (nickname2 = author.getNickname()) != null) {
                    str = nickname2;
                }
                jSONObject.put("init_aweme_nickname", str);
                jSONObject.put("initaweme_position", this.k);
            }
            EventCenter.enqueueEvent(new Event("event_search_inner_flow_page", System.currentTimeMillis(), new ReadableMapImpl(jSONObject)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.spi.FeedStatusMonitorComponent", "send", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
