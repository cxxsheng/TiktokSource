package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C1666710tMg;
import X.C1672400tVr;
import X.C1680320tid;
import X.C816640Vtz;
import X.C819040Vxr;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public abstract class FeedBottomBaseModule extends FeedEntryModule {
    public static final C1666710tMg c = new Object() { // from class: X.0tMg
    };
    public Context b;

    public boolean LJJIIZI() {
        return false;
    }

    public boolean LJJIJ() {
        return false;
    }

    public void LJJIJIIJI() {
    }

    public abstract int LJJIJIIJIL(Aweme aweme, VideoItemParams videoItemParams, String str);

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.ENTRY_BOTTOM_BAR;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public DisplayStatus LJIL() {
        return DisplayStatus.NOT_INIT;
    }

    public FeedBottomBaseModule() {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public String LJJII() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public FeedBottomBaseModule(int i) {
        super(i);
    }

    public FeedBottomBaseModule(Object obj) {
        super(-1);
    }

    @Override // X.InterfaceC1666740tMj
    public C819040Vxr LIZ(QModel qModel) {
        return C816640Vtz.LIZ(this, qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0178  */
    /* JADX WARN: Type inference failed for: r0v69, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int LJJ(com.ss.android.ugc.aweme.kiwi.model.QModel r13) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule.LJJ(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1672400tVr.LIZ("feed_bottom_layout")) {
            INitaView nitaView = Nita.INSTANCE.getNitaView("feed_bottom_layout");
            nitaView.getClass();
            return C1680320tid.LIZ(nitaView, R.layout.common_feed_bottom_view_layout, (Activity) context, true);
        }
        System.currentTimeMillis();
        try {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.common_feed_bottom_view_layout);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.fee135", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.common_feed_bottom_view_layout, viewGroup, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        System.currentTimeMillis();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
