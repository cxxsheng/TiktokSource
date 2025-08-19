package com.bytedance.android.xr.fusion.feedshare;

import X.C1812340x9Z;
import X.C1812730xAC;
import X.C1822560xQ3;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class XrBaseFeedShareEventCallback implements IXrFeedShareEventCallback, ByteXGenericLifecycleObserver {
    public final WeakReference<AppCompatActivity> a;
    public final List<C1812340x9Z> b;

    public abstract void LIZ(Fragment fragment);

    public abstract void LIZIZ(Fragment fragment);

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onActivityInfoChanged(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onApplyFeedShareResult(boolean z) {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onCurrentSelectPageChanged(String str, HashMap<String, String> map) {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onFeedShareDebugInfoShow(String debugInfo) {
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onFeedShareFinish() {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onFeedShareFragmentHide(Fragment fragment, boolean z, boolean z2, Function0<Unit> function0) {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onFeedShareFragmentShow(Fragment fragment, boolean z, Function0<Unit> function0) {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onFeedShareFragmentShowInvisible(Fragment fragment) {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onFeedShareVideoPause() {
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onInitRoomABAbility(FeedShareRoomABInfo roomABInfo) {
        Intrinsics.checkNotNullParameter(roomABInfo, "roomABInfo");
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onScreenUserChange(long j) {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PendingOperation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PendingOperation[] $VALUES;
        public static final PendingOperation DESTROY;
        public static final PendingOperation INIT;

        public static EnumEntries<PendingOperation> getEntries() {
            return $ENTRIES;
        }

        public static PendingOperation[] values() {
            return (PendingOperation[]) $VALUES.clone();
        }

        static {
            PendingOperation pendingOperation = new PendingOperation("INIT", 0);
            INIT = pendingOperation;
            PendingOperation pendingOperation2 = new PendingOperation("DESTROY", 1);
            DESTROY = pendingOperation2;
            PendingOperation[] pendingOperationArr = {pendingOperation, pendingOperation2};
            $VALUES = pendingOperationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pendingOperationArr);
        }

        public static PendingOperation valueOf(String str) {
            return (PendingOperation) Enum.valueOf(PendingOperation.class, str);
        }

        public PendingOperation(String str, int i) {
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final synchronized void onResume() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume pendingList = ");
        sb.append(this.b);
        sb.append(" ,size=");
        sb.append(((ArrayList) this.b).size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrBaseFeedShareEventCallback", StringBuilderCache.release(sb), 1);
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            C1812340x9Z c1812340x9Z = (C1812340x9Z) it.next();
            Fragment fragment = c1812340x9Z.LIZ.get();
            if (fragment != null) {
                int i = C1812730xAC.LIZ[c1812340x9Z.LIZIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        LIZ(fragment);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    LIZIZ(fragment);
                }
            }
        }
        ((ArrayList) this.b).clear();
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public synchronized void onFeedShareFragmentInit(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        LIZIZ(fragment);
    }

    public XrBaseFeedShareEventCallback(WeakReference<AppCompatActivity> hostRef) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(hostRef, "hostRef");
        this.a = hostRef;
        this.b = new ArrayList();
        AppCompatActivity appCompatActivity = hostRef.get();
        if (appCompatActivity != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public synchronized void onFeedShareFragmentDestroy(Fragment fragment) {
        AppCompatActivity appCompatActivity = this.a.get();
        if (appCompatActivity == null) {
            return;
        }
        if (appCompatActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            if (fragment != null) {
                LIZ(fragment);
            }
        } else if (fragment != null) {
            ((ArrayList) this.b).add(new C1812340x9Z(new WeakReference(fragment), PendingOperation.DESTROY));
        }
    }

    @Override // com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback
    public void onFirstInsertAwemeGet(String aid, String ownerUid, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(ownerUid, "ownerUid");
    }
}
