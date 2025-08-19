package com.lynx.tasm.behavior.ui.list;

import android.graphics.Rect;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.LynxListEvent;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class AppearEventCourierImplV2 implements AppearEventCourierInterface {
    public final CallBack mCallBack;
    public final EventEmitter mEventEmitter;
    public final Handler mHandler;
    public long mLastUpdateTimeStamp;
    public final HashSet<CellInfo> mLastVisibleCells = new HashSet<>();
    public final RecyclerView mRecyclerView;
    public final Rect mScreenRect;
    public final int[] mViewLocationOnScreen;
    public final Rect mViewRect;

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void holderAttached(ListViewHolder listViewHolder) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListNodeAttached(ListViewHolder listViewHolder) {
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListNodeDetached(ListViewHolder listViewHolder) {
    }

    public class CallBack implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            AppearEventCourierImplV2.this.onListContentChange(true);
        }

        public CallBack() {
        }
    }

    public class CellInfo {
        public String mKey;
        public int mPosition;
        public int mSign;

        public int hashCode() {
            return this.mSign << (this.mPosition + 16);
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CellInfo)) {
                return false;
            }
            CellInfo cellInfo = (CellInfo) obj;
            if (cellInfo.mSign != this.mSign || cellInfo.mPosition != this.mPosition || !TextUtils.equals(cellInfo.mKey, this.mKey)) {
                return false;
            }
            return true;
        }

        public CellInfo(int i, int i2, String str) {
            this.mSign = i;
            this.mPosition = i2;
            this.mKey = str;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListLayout() {
        onListContentChange(false);
    }

    private void addTreeObserver() {
        ViewTreeObserver viewTreeObserver = this.mRecyclerView.getViewTreeObserver();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: com.lynx.tasm.behavior.ui.list.AppearEventCourierImplV2.1
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public void onDraw() {
                AppearEventCourierImplV2.this.onListContentChange(false);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, new ViewTreeObserver.OnScrollChangedListener() { // from class: com.lynx.tasm.behavior.ui.list.AppearEventCourierImplV2.2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                AppearEventCourierImplV2.this.onListContentChange(false);
            }
        });
    }

    public class ListScrollListener extends RecyclerView.OnScrollListener {
        public ListScrollListener() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                AppearEventCourierImplV2.this.onListContentChange(true);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            AppearEventCourierImplV2.this.onListContentChange(false);
        }
    }

    private boolean checkViewAppearedOnScreen(View view) {
        this.mViewRect.set(0, 0, view.getWidth(), view.getHeight());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.mViewLocationOnScreen);
        Rect rect = this.mViewRect;
        int[] iArr = this.mViewLocationOnScreen;
        rect.offset(iArr[0], iArr[1]);
        return this.mViewRect.intersect(this.mScreenRect);
    }

    public void onListContentChange(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z && jCurrentTimeMillis - this.mLastUpdateTimeStamp < 200) {
            return;
        }
        this.mLastUpdateTimeStamp = jCurrentTimeMillis;
        QmiHandler.removeCallbacks2(this.mHandler, this.mCallBack);
        long jNanoTime = System.nanoTime();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.mRecyclerView.getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mRecyclerView, i);
            ListViewHolder listViewHolder = (ListViewHolder) this.mRecyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            UIComponent uIComponent = listViewHolder.getUIComponent();
            if (uIComponent != null && uIComponent.getEvents() != null && (uIComponent.getEvents().containsKey("nodeappear") | uIComponent.getEvents().containsKey("nodedisappear")) && checkViewAppearedOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                CellInfo cellInfo = new CellInfo(listViewHolder.getUIComponent().getSign(), listViewHolder.getLayoutPosition(), listViewHolder.getUIComponent().getItemKey());
                hashSet.add(cellInfo);
                if (!this.mLastVisibleCells.contains(cellInfo)) {
                    arrayList.add(cellInfo);
                }
            }
        }
        this.mLastVisibleCells.removeAll(hashSet);
        Iterator<CellInfo> it = this.mLastVisibleCells.iterator();
        while (it.hasNext()) {
            sendNodeEvent("nodedisappear", it.next());
        }
        this.mLastVisibleCells.clear();
        this.mLastVisibleCells.addAll(hashSet);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            sendNodeEvent("nodeappear", (CellInfo) it2.next());
        }
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onListContentChange time ");
            sb.append((System.nanoTime() - jNanoTime) / 1000);
            sb.append(" us");
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        if (!z) {
            this.mHandler.postDelayed(this.mCallBack, 200L);
        }
    }

    public AppearEventCourierImplV2(EventEmitter eventEmitter, RecyclerView recyclerView) {
        Rect rect = new Rect();
        this.mScreenRect = rect;
        this.mViewLocationOnScreen = new int[2];
        this.mViewRect = new Rect();
        this.mLastUpdateTimeStamp = 0L;
        DisplayMetrics realScreenDisplayMetrics = DisplayMetricsHolder.getRealScreenDisplayMetrics(recyclerView.getContext());
        rect.set(0, 0, realScreenDisplayMetrics.widthPixels, realScreenDisplayMetrics.heightPixels);
        this.mEventEmitter = eventEmitter;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppearEventCourierImplV2_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mCallBack = new CallBack();
        this.mRecyclerView = recyclerView;
        recyclerView.addOnScrollListener(new ListScrollListener());
        addTreeObserver();
    }

    private void sendNodeEvent(String str, CellInfo cellInfo) {
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendNodeEvent ");
            sb.append(str);
            sb.append("  ");
            sb.append(cellInfo.mPosition);
            sb.append(" ");
            sb.append(cellInfo.mKey);
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        LynxListEvent lynxListEventCreateListEvent = LynxListEvent.createListEvent(cellInfo.mSign, str);
        lynxListEventCreateListEvent.addDetail("position", Integer.valueOf(cellInfo.mPosition));
        lynxListEventCreateListEvent.addDetail("key", cellInfo.mKey);
        this.mEventEmitter.sendCustomEvent(lynxListEventCreateListEvent);
    }
}
