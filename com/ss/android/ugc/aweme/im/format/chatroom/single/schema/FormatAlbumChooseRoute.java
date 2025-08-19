package com.ss.android.ugc.aweme.im.format.chatroom.single.schema;

import X.C0IUU;
import X.C1326210kVU;
import X.C1716610ufA;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.format.albumchoose.FormatAlbumChooseDialog;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatAlbumChooseLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatAlbumChooseRoute extends BaseActionbarRoute {
    public static final C1716610ufA Companion = new Object() { // from class: X.0ufA
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.TRUE;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link_text", "video_choose");
        EventBusWrapper.post(new C0IUU("format_link_message_click", linkedHashMap));
        RipsServiceLogic ripsServiceLogic = (RipsServiceLogic) RipsDslKt.getRipsService(context, FormatAlbumChooseLogic.class, RipsScene.ChatRoom);
        if (ripsServiceLogic != null) {
            SessionInfo sessionInfo = (SessionInfo) ripsServiceLogic.getInjectionAware().get(SessionInfo.class, null);
            FragmentManager childFragmentManager = ((Fragment) ripsServiceLogic.getInjectionAware().get(Fragment.class, null)).getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            C1326210kVU c1326210kVU = FormatAlbumChooseDialog.Companion;
            Bundle bundle2 = new Bundle();
            bundle2.putString("conversation_id", sessionInfo.getConversationId());
            c1326210kVU.getClass();
            FormatAlbumChooseDialog formatAlbumChooseDialog = new FormatAlbumChooseDialog();
            formatAlbumChooseDialog.setArguments(bundle2);
            formatAlbumChooseDialog.show(childFragmentManager, "FormatAlbumChooseDialog");
        }
        return Boolean.TRUE;
    }
}
