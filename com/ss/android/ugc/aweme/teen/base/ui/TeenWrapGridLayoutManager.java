package com.ss.android.ugc.aweme.teen.base.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;

/* loaded from: classes22.dex */
public class TeenWrapGridLayoutManager extends GridLayoutManager {
    public final boolean a;
    public int b;

    public TeenWrapGridLayoutManager(FragmentActivity fragmentActivity, int i) {
        super(fragmentActivity, i);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ui.tee27", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
        if (this.a) {
            if (this.b <= 0) {
                this.b = ScreenUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) / 3;
            }
            int i = this.b;
            if (i >= 0) {
                iArr[1] = i;
                return;
            }
            return;
        }
        super.calculateExtraLayoutSpace(state, iArr);
    }

    public TeenWrapGridLayoutManager(Context context, int i, boolean z) {
        super(context, i);
        this.a = z;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iScrollVerticallyBy = 0;
        try {
            try {
                iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
                return iScrollVerticallyBy;
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ui.tee27", "com_ss_android_ugc_aweme_teen_base_ui_TeenWrapGridLayoutManager__scrollVerticallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                return iScrollVerticallyBy;
            }
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.ba.ui.tee27", "com_ss_android_ugc_aweme_teen_base_ui_TeenWrapGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return iScrollVerticallyBy;
        }
    }

    public TeenWrapGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
