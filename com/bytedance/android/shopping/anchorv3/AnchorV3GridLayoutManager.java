package com.bytedance.android.shopping.anchorv3;

import X.C0CQY;
import X.C0D4B;
import X.C0D4L;
import X.C2214451Bey;
import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C328890Co8;
import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class AnchorV3GridLayoutManager extends StaggeredGridLayoutManager {
    public final Set<C0CQY> a;
    public C328890Co8 b;

    static {
        new Object() { // from class: X.0CQW
        };
    }

    public AnchorV3GridLayoutManager() {
        super(2, 1);
        this.a = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onRestoreInstanceState(Parcelable parcelable) {
        C0D4B.LIZ(C328890Co8.LJ, "call onRestoreInstanceState");
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.anc25", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            EnsureManager.ensureNotReachHere(e, "AnchorV4Adapter");
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Detail");
            C2214451Bey c2214451Bey = new C2214451Bey();
            c2214451Bey.LIZ = "AnchorV4Adapter";
            c2214451Bey.LIZIZ = "onLayoutChildren";
            c2214451Bey.LIZJ = e.getMessage();
            c2214471Bf0LIZ.LJ(4, c2214451Bey.LIZ());
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
            int i2 = i - iScrollVerticallyBy;
            if (i2 > 0) {
                Iterator<C0CQY> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().LJIJ();
                }
                return iScrollVerticallyBy;
            }
            if (i2 < 0) {
                Iterator<C0CQY> it2 = this.a.iterator();
                while (it2.hasNext()) {
                    it2.next().LJIIZILJ();
                }
                return iScrollVerticallyBy;
            }
            return iScrollVerticallyBy;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.anc25", "com_bytedance_android_shopping_anchorv3_AnchorV3GridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            super.onItemsUpdated(recyclerView, i, i2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.anc25", "oiteupd", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C328890Co8 c328890Co8 = this.b;
            if (c328890Co8 != null) {
                c328890Co8.LIZIZ(recyclerView, this);
            }
            EnsureManager.ensureNotReachHere(th, "onItemsUpdated1 # positionStart: " + i + "，itemCount: " + i2);
            StringBuilder sb = new StringBuilder("onItemsUpdated1 positionStart:");
            sb.append(i);
            sb.append("，itemCount:");
            sb.append(i2);
            sb.append("，crashInfo:");
            C328890Co8 c328890Co82 = this.b;
            if (c328890Co82 != null) {
                string = c328890Co82.toString();
            } else {
                string = null;
            }
            sb.append(string);
            String string2 = sb.toString();
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Detail");
            C2214451Bey c2214451Bey = new C2214451Bey();
            c2214451Bey.LIZ = "AnchorV4Adapter";
            c2214451Bey.LIZIZ = "onItemsUpdated1";
            c2214451Bey.LIZJ = string2;
            c2214471Bf0LIZ.LJ(4, c2214451Bey.LIZ());
            C0D4L.LIZ.getClass();
            C0D4L.LIZIZ(string2, th);
            if (!ECSettingKeys.getTRY_STOP_ANCHOR_V4_EXCEPTION()) {
                throw th;
            }
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            if (ECSettingKeys.getTRY_FIX_ANCHOR_V4_CRASH()) {
                ExceptionFixer.LIZ.getClass();
                ExceptionFixer.LIZ(this);
            }
            super.onItemsUpdated(recyclerView, i, i2, obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc.anc25", "oiteupd", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            C328890Co8 c328890Co8 = this.b;
            if (c328890Co8 != null) {
                c328890Co8.LIZIZ(recyclerView, this);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onItemsUpdated2 # positionStart: ");
            sb.append(i);
            sb.append("，itemCount: ");
            sb.append(i2);
            EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onItemsUpdated2 positionStart:");
            sb2.append(i);
            sb2.append("，itemCount:");
            sb2.append(i2);
            sb2.append("，crashInfo:");
            C328890Co8 c328890Co82 = this.b;
            if (c328890Co82 != null) {
                string = c328890Co82.toString();
            } else {
                string = null;
            }
            sb2.append(string);
            String strRelease = StringBuilderCache.release(sb2);
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Detail");
            C2214451Bey c2214451Bey = new C2214451Bey();
            c2214451Bey.LIZ = "AnchorV4Adapter";
            c2214451Bey.LIZIZ = "onItemsUpdated2";
            c2214451Bey.LIZJ = strRelease;
            c2214471Bf0LIZ.LJ(4, c2214451Bey.LIZ());
            C0D4L.LIZ.getClass();
            C0D4L.LIZIZ(strRelease, th);
            if (!ECSettingKeys.getTRY_STOP_ANCHOR_V4_EXCEPTION()) {
                throw th;
            }
        }
    }
}
