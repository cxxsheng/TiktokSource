package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.C0LKR;
import X.C1754270vdu;
import X.C1754620veT;
import X.InterfaceC1857730yKm;
import android.view.View;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class SnapshotInteract extends SessionInteract {
    public final InterfaceC1857730yKm h;

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        this.h.LIZLLL(new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SnapshotInteract$buildUIState$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                C0LKR c0lkr;
                View v = view2;
                num.intValue();
                num2.intValue();
                Intrinsics.checkNotNullParameter(view, "<unused var>");
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(map, "<unused var>");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ignore click snapshot with type=");
                sb.append(this.this$0.h.getType());
                sb.append(", id=");
                sb.append(this.this$0.h.getId());
                IMLog.e("ripsSession/snapshot", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ripsSession snapshot ignore click with type=");
                sb2.append(this.this$0.h.getType());
                sb2.append(", id=");
                sb2.append(this.this$0.h.getId());
                Ensure.ensureNotReachHere(StringBuilderCache.release(sb2));
                if (this.this$0.h.getType() == 0 || this.this$0.h.getType() == 20) {
                    String id = this.this$0.h.getId();
                    long jLJ = C1754620veT.LJ(id);
                    if (jLJ != -1 || (id != null && StringsKt__StringsKt.contains$default((CharSequence) id, (CharSequence) Constants.COLON_SEPARATOR, false, 2, (Object) null))) {
                        c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                        c0lkr.LIZIZ = String.valueOf(jLJ);
                        c0lkr.LIZLLL = id;
                    } else {
                        c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                        c0lkr.LIZLLL = id;
                    }
                    C1754270vdu.LIZIZ().LJJLIIIJJI(v.getContext(), c0lkr.LIZ(), null);
                }
                return Unit.INSTANCE;
            }
        });
        return this.h;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SnapshotInteract(InterfaceC1857730yKm state, long j) {
        Intrinsics.checkNotNullParameter(state, "state");
        String id = state.getId();
        super(id == null ? "" : id, state.getType(), j);
        this.h = state;
        DefaultMessageTabFlavorService.LJIJI().LIZ(state);
    }
}
