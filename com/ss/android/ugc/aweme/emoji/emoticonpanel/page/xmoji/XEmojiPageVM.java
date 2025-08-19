package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.xmoji;

import X.AbstractC1739910vGk;
import X.AbstractC1740950vIQ;
import X.C1739340vFp;
import X.C1739530vG8;
import X.C1739970vGq;
import X.C1740410vHY;
import X.C1740430vHa;
import X.C1740500vHh;
import X.C1740530vHk;
import X.C1740870vII;
import X.C1740940vIP;
import X.C1741630vJW;
import X.C1741960vK3;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.XEmojiRawData;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class XEmojiPageVM extends AbstractC1739910vGk {
    public static final /* synthetic */ int LJIILIIL = 0;
    public List<? extends Emoji> LJIIL;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 6;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        emojiItem.LJIIIIZZ = "click_xmoji_panel";
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) {
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ;
        if ((abstractC1740950vIQ instanceof C1740870vII) && abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LJI(C1741960vK3.LIZ);
        }
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILJJIL(String str, C1740410vHY c1740410vHY) {
        C1739970vGq c1739970vGq;
        List<? extends Emoji> list = this.LJIIL;
        if (list != null && !list.isEmpty()) {
            c1739970vGq = new C1739970vGq(C1740530vHk.LIZ, LJIILIIL(list));
        } else {
            c1739970vGq = new C1739970vGq(C1740500vHh.LIZ, CollectionsKt__CollectionsKt.emptyList());
        }
        this.LJFF.setValue(c1739970vGq);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XEmojiPageVM(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        C1740870vII c1740870vII;
        ViewGroup viewGroup;
        super(panelVM, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        LifecycleOwner lifecycleOwnerLIZ = null;
        if (PlatformAbility.LIZIZ.getLegacy().LJJJJ(3) && (viewGroup = panelVM.LJ) != null) {
            lifecycleOwnerLIZ = ViewTreeLifecycleOwner.get(viewGroup);
        }
        AbstractC1740950vIQ abstractC1740950vIQ2 = this.LIZIZ;
        if ((abstractC1740950vIQ2 instanceof C1740870vII) && (c1740870vII = (C1740870vII) abstractC1740950vIQ2) != null) {
            Context context = panelVM.LIZ;
            ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 17);
            Intrinsics.checkNotNullParameter(context, "context");
            c1740870vII.LIZJ = aLambdaS918S0100000_34;
            ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
            if (lifecycleOwnerLIZ == null && (lifecycleOwnerLIZ = C1740940vIP.LIZ(context)) == null) {
                return;
            }
            MutableLiveData<XEmojiRawData> mutableLiveData = C1741630vJW.LIZIZ;
            mutableLiveData.removeObservers(lifecycleOwnerLIZ);
            mutableLiveData.observe(lifecycleOwnerLIZ, new AObjectS144S0100000_4(aLambdaS918S0100000_34, 30));
        }
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (emoji.LIZ()) {
            C1739530vG8 c1739530vG8LIZ = C1739340vFp.LIZ(this.LIZJ, v, emoji, 6);
            int i2 = this.LIZLLL;
            c1739530vG8LIZ.LJ = (i - 1) % i2;
            c1739530vG8LIZ.LJFF = i2;
            this.LIZ.LJII.tryEmit(new C1740430vHa(c1739530vG8LIZ));
            return super.LJIIJ(v, i, emoji);
        }
        return false;
    }
}
