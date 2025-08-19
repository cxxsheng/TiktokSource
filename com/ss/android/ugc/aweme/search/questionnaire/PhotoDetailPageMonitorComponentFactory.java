package com.ss.android.ugc.aweme.search.questionnaire;

import X.C1068860doP;
import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.PhotosPage;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class PhotoDetailPageMonitorComponentFactory implements IFlowPageComponentFactory {
    public static PhotoDetailPageMonitorComponentFactory LIZLLL() {
        return new PhotoDetailPageMonitorComponentFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final List<PhotosPage> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new PhotosPage[]{PhotosPage.DETAIL_NEW, PhotosPage.DETAIL_OLD});
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final InterfaceC1071980dtR LIZJ(final InterfaceC1071960dtP pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return new AbsFlowPageComponent(pageContext) { // from class: X.0am3
            @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1072050dtY
            public final void onFinish() {
                String aid;
                String desc;
                String nickname;
                String aid2;
                String desc2;
                User author;
                String nickname2;
                User author2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("event_source", 4);
                    Aweme awemeLIZJ = LIZJ();
                    String str = "";
                    if (awemeLIZJ == null || (aid = awemeLIZJ.getAid()) == null) {
                        aid = "";
                    }
                    jSONObject.put("aweme_id", aid);
                    Aweme awemeLIZJ2 = LIZJ();
                    if (awemeLIZJ2 == null || (desc = awemeLIZJ2.getDesc()) == null) {
                        desc = "";
                    }
                    jSONObject.put("aweme_desc", desc);
                    Aweme awemeLIZJ3 = LIZJ();
                    if (awemeLIZJ3 == null || (author2 = awemeLIZJ3.getAuthor()) == null || (nickname = author2.getNickname()) == null) {
                        nickname = "";
                    }
                    jSONObject.put("aweme_nickname", nickname);
                    Aweme awemeLIZJ4 = LIZJ();
                    if (awemeLIZJ4 == null || (aid2 = awemeLIZJ4.getAid()) == null) {
                        aid2 = "";
                    }
                    jSONObject.put("init_aweme_id", aid2);
                    Aweme awemeLIZJ5 = LIZJ();
                    if (awemeLIZJ5 == null || (desc2 = awemeLIZJ5.getDesc()) == null) {
                        desc2 = "";
                    }
                    jSONObject.put("init_aweme_desc", desc2);
                    Aweme awemeLIZJ6 = LIZJ();
                    if (awemeLIZJ6 != null && (author = awemeLIZJ6.getAuthor()) != null && (nickname2 = author.getNickname()) != null) {
                        str = nickname2;
                    }
                    jSONObject.put("init_aweme_nickname", str);
                    EventCenter.enqueueEvent(new Event("event_search_inner_flow_page", System.currentTimeMillis(), new ReadableMapImpl(jSONObject)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.que.PhotoDetailPageMonitorComponent", "send", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(pageContext);
                Intrinsics.checkNotNullParameter(pageContext, "pageContext");
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final boolean LIZ(C1068860doP pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        return Intrinsics.areEqual(pageData.LIZ.getEventType(), "general_search");
    }
}
