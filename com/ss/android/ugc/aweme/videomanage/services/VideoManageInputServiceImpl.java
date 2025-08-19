package com.ss.android.ugc.aweme.videomanage.services;

import X.InterfaceC1350180l89;
import android.content.Context;
import android.text.SpannableString;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ixigua.create.protocol.videomanage.input.IVideoManageInputService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoManageInputServiceImpl implements IVideoManageInputService {
    public static final VideoManageInputServiceImpl INSTANCE = new VideoManageInputServiceImpl();

    @Override // com.ixigua.create.protocol.videomanage.input.IVideoManageInputService
    public InterfaceC1350180l89 getVideoManageNavAdapter() {
        return new InterfaceC1350180l89() { // from class: X.0l0v
            @Override // X.InterfaceC1350180l89
            public final String LIZJ() {
                return C0RF0.LIZ(C2317371Fga.LIZ, "video_manage_search_history_word").LIZ.getString("edit_video_manage_search_history_word", "");
            }

            @Override // X.InterfaceC1350180l89
            public final SpannableString LIZ(CharSequence charSequence) {
                return new SpannableString(charSequence);
            }

            @Override // X.InterfaceC1350180l89
            public final void LIZIZ(String str) {
                C0RF0.LIZ(C2317371Fga.LIZ, "video_manage_search_history_word").LIZ.getString("edit_video_manage_search_history_word", str);
            }

            @Override // X.InterfaceC1350180l89
            public final void LIZLLL(Context context, String itemID) {
                Intrinsics.checkNotNullParameter(itemID, "itemID");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://aweme/detail/");
                sb.append(itemID);
                SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
            }
        };
    }
}
