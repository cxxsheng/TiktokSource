package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello;

import X.AbstractC1712810uZ2;
import X.C1729570v04;
import X.C1729580v05;
import X.C1730810v24;
import Y.ASListenerS23S0100000_34;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SayHelloNewDelegate extends AbstractC1712810uZ2 {
    public RecyclerView LJIIIZ;
    public C1730810v24 LJIIJ;
    public int LJIIJJI;
    public final String LJIIL;

    @Override // X.AbstractC1712810uZ2
    public final String LJFF() {
        return this.LJIIL;
    }

    @Override // X.AbstractC1712810uZ2
    public final List<Emoji> LJ() {
        List<Emoji> jokerEmojiList;
        C1729580v05 c1729580v05 = C1729570v04.LIZ;
        SayHelloContent sayHelloContent = this.LIZLLL;
        if (sayHelloContent != null) {
            jokerEmojiList = sayHelloContent.getJokerEmojiList(LJI());
        } else {
            jokerEmojiList = null;
        }
        return C1729570v04.LIZ(jokerEmojiList);
    }

    @Override // X.AbstractC1712810uZ2
    public final void LJIIIZ() {
        super.LJIIIZ();
        this.LJIIIZ = (RecyclerView) LIZLLL(R.id.wnb);
        C1730810v24 c1730810v24 = new C1730810v24();
        this.LJIIJ = c1730810v24;
        c1730810v24.y = new ALambdaS971S0100000_34(this, 35);
        RecyclerView recyclerView = this.LJIIIZ;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        C1730810v24 c1730810v242 = this.LJIIJ;
        if (c1730810v242 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1730810v242 = null;
        }
        recyclerView.setAdapter(c1730810v242);
        RecyclerView recyclerView3 = this.LJIIIZ;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(this.LIZIZ, 0, false));
        RecyclerView recyclerView4 = this.LJIIIZ;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.addOnScrollListener(new ASListenerS23S0100000_34(this, 14));
    }

    @Override // X.AbstractC1712810uZ2
    public final String LJIIIIZZ() {
        boolean z;
        int i;
        List<Emoji> listSubList;
        Object objValueOf;
        List<Emoji> listLJ = LJ();
        if (listLJ != null && !listLJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String strRelease = "";
        if (!z && (i = this.LJIIJJI) >= 0) {
            if (i + 1 >= LJ().size()) {
                listSubList = LJ();
            } else {
                listSubList = LJ().subList(0, this.LJIIJJI + 1);
            }
            int size = listSubList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Emoji emoji = listSubList.get(i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                String jokerId = emoji.getJokerId();
                if (jokerId != null && jokerId.length() != 0) {
                    objValueOf = emoji.getJokerId();
                } else {
                    objValueOf = Long.valueOf(emoji.getId());
                }
                sb.append(objValueOf);
                strRelease = StringBuilderCache.release(sb);
                if (i2 != listSubList.size() - 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
        }
        return strRelease;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SayHelloNewDelegate(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LJIIJJI = -1;
        this.LJIIL = "joker";
    }

    @Override // X.AbstractC1712810uZ2
    public final void LIZJ(boolean z) {
        int i;
        RecyclerView recyclerView = this.LJIIIZ;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        recyclerView.setVisibility(i);
    }

    @Override // X.AbstractC1712810uZ2
    public final void LIZ(Message msg, Message message, SayHelloContent content, int i) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        C1730810v24 c1730810v24 = this.LJIIJ;
        if (c1730810v24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1730810v24 = null;
        }
        SessionInfo sessionInfo = this.LJIIIIZZ;
        c1730810v24.getClass();
        c1730810v24.z = sessionInfo;
        c1730810v24.A = "friend_greeting";
        super.LIZ(msg, message, content, i);
        LIZJ(true);
        C1730810v24 c1730810v242 = this.LJIIJ;
        if (c1730810v242 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1730810v242 = null;
        }
        c1730810v242.submitList(LJ(), null);
    }
}
