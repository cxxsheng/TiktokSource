package com.ss.android.ugc.aweme.im.business.chat.feature.audio.logic;

import X.C1708080uRP;
import X.C1719100ujB;
import X.C1727070uw2;
import X.InterfaceC1719110ujC;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioTouchApi;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AudioTouchLogic extends BasicRipsLogic<C1708080uRP> {
    public C1719100ujB audioTouchHelper;

    public final C1719100ujB getAudioTouchHelper() {
        return this.audioTouchHelper;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.audioTouchHelper.LIZ.clear();
    }

    public final void setAudioTouchHelper(C1719100ujB c1719100ujB) {
        Intrinsics.checkNotNullParameter(c1719100ujB, "<set-?>");
        this.audioTouchHelper = c1719100ujB;
    }

    public final void init(AudioTouchApi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1719100ujB c1719100ujB = this.audioTouchHelper;
        c1719100ujB.getClass();
        c1719100ujB.LIZIZ = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioTouchLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.audioTouchHelper = new C1719100ujB();
        C1727070uw2.LIZ((Fragment) getInjectionAware().get(Fragment.class, null), "audio_touch_helper", this.audioTouchHelper);
    }

    public final boolean onTouchDragEvent(View view, MotionEvent motionEvent) {
        Iterator<InterfaceC1719110ujC> it = this.audioTouchHelper.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1719110ujC next = it.next();
            Intrinsics.checkNotNull(view);
            Intrinsics.checkNotNull(motionEvent);
            if (next.LIZ(view, motionEvent)) {
                return true;
            }
        }
        return false;
    }
}
