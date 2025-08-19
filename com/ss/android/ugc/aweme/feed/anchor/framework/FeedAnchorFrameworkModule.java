package com.ss.android.ugc.aweme.feed.anchor.framework;

import X.AbstractC795450V2e;
import X.C19QG;
import X.C792430Uw2;
import X.C807160Veh;
import X.C819040Vxr;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedAnchorFrameworkModule extends FeedEntryModule implements C19QG {
    public static final /* synthetic */ int e = 0;
    public final FeedAnchorFrameworkPresenter b;
    public final C792430Uw2 c;
    public final QAvoidModuleType d;

    static {
        new C807160Veh();
    }

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
    }

    @Override // X.InterfaceC792730UwW
    public int priority() {
        return 2;
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.c;
    }

    @Override // X.InterfaceC1666740tMj
    public QEntry LJ() {
        return QEntry.ENTRY_ANCHOR;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        return this.b;
    }

    public FeedAnchorFrameworkModule() {
        super((Object) null);
        this.b = new FeedAnchorFrameworkPresenter(LJIJ());
        this.c = C792430Uw2.LIZIZ;
        this.d = QAvoidModuleType.Component;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return super.handleVisibility(i);
    }

    @Override // X.InterfaceC1666740tMj
    public C819040Vxr LIZ(QModel qModel) {
        return new C819040Vxr(priority());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        return C807160Veh.LIZ(qModel, LJIJ());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C807160Veh.LIZIZ(context, R.layout.__res_0x7f0d1f7d, viewGroup, true);
    }
}
