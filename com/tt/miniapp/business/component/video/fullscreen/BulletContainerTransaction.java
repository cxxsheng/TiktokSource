package com.tt.miniapp.business.component.video.fullscreen;

import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.lift.LiftLayout;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BulletContainerTransaction extends FullScreenTransaction {
    public boolean mBulletContainerHidden;

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void enterFullScreen() {
        LiftLayout mContentView;
        ConcurrentHashMap<View, BulletLocation> concurrentHashMap;
        Set<View> setKeySet;
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage != null && (mContentView = currentPage.getMContentView()) != null && (concurrentHashMap = mContentView.mBulletContainers) != null && (setKeySet = concurrentHashMap.keySet()) != null) {
            for (View view : setKeySet) {
                if (view.getVisibility() == 0) {
                    view.setVisibility(4);
                    this.mBulletContainerHidden = true;
                }
            }
        }
        Set<View> setKeySet2 = ((MiniAppViewService) this.mContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().getMBulletContainers().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "mContext.getService(Mini…().mBulletContainers.keys");
        for (View view2 : setKeySet2) {
            if (view2.getVisibility() == 0) {
                view2.setVisibility(4);
                this.mBulletContainerHidden = true;
            }
        }
    }

    @Override // com.tt.miniapp.business.component.video.fullscreen.FullScreenTransaction
    public void exitFullScreen() {
        LiftLayout mContentView;
        ConcurrentHashMap<View, BulletLocation> concurrentHashMap;
        Set<View> setKeySet;
        if (!this.mBulletContainerHidden) {
            return;
        }
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage != null && (mContentView = currentPage.getMContentView()) != null && (concurrentHashMap = mContentView.mBulletContainers) != null && (setKeySet = concurrentHashMap.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(0);
            }
        }
        Set<View> setKeySet2 = ((MiniAppViewService) this.mContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().getMBulletContainers().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "mContext.getService(Mini…().mBulletContainers.keys");
        Iterator<T> it2 = setKeySet2.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setVisibility(0);
        }
        this.mBulletContainerHidden = false;
    }

    public BulletContainerTransaction(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }
}
