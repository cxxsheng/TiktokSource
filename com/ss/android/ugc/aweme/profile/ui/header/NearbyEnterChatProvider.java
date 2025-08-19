package com.ss.android.ugc.aweme.profile.ui.header;

import X.C19308510Zc;
import X.C19348710g6;
import X.C2401111IsM;
import X.InterfaceC19310510Zw;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NearbyEnterChatProvider implements InterfaceC19310510Zw {
    @Override // X.InterfaceC19310510Zw
    public final void LIZIZ(C19308510Zc context, EnterChatParamsV2.BusinessExtra extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
    }

    @Override // X.InterfaceC19310510Zw
    public final void LIZ(C19308510Zc context, final Map<String, String> extra) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C19348710g6 c19348710g6 = context.LIZIZ;
        String str = null;
        if (c19348710g6 != null) {
            aweme = c19348710g6.LIZIZ;
            str = c19348710g6.LJFF;
        } else {
            aweme = null;
        }
        C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(aweme, str, "enter_chat", new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.profile.ui.header.NearbyEnterChatProvider$providerMobExtra$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str2, String str3) {
                String str4 = str2;
                String str5 = str3;
                if (str4 != null) {
                    Map<String, String> map = extra;
                    if (str5 == null) {
                        str5 = "";
                    }
                    map.put(str4, str5);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
