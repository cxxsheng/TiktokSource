package com.bytedance.android.livesdk.viewmodel;

import X.C06WQ;
import X.C1163904aA;
import Y.AObjectS141S0100000_1;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DrawCleanScreenViewModel extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final NextLiveData a = new NextLiveData();
    public boolean b;
    public boolean c;
    public final NextLiveData<Boolean> d;

    public DrawCleanScreenViewModel() {
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(Boolean.FALSE);
        this.d = nextLiveData;
    }

    public final void al1() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawCleanScreenViewModel?.clearCleanMode()   ");
        sb.append(this.c);
        sb.append("  ");
        if (GlobalHandler.LIZIZ() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.i("ricardo_", StringBuilderCache.release(sb));
        NextLiveData<Boolean> nextLiveData = this.d;
        if (nextLiveData != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        this.c = false;
        this.a.postValue(Boolean.FALSE);
    }

    public final void bl1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawCleanScreenViewModel?.enterCleanMode()    ");
        sb.append(this.c);
        ALogger.i("ricardo_", StringBuilderCache.release(sb));
        this.b = true;
        NextLiveData<Boolean> nextLiveData = this.d;
        if (nextLiveData != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
        this.c = true;
        this.a.postValue(Boolean.TRUE);
        this.a.observeForever(new C1163904aA(AFLambdaS355S0000000_3.get$arr$(520)));
    }

    public final void Yk1(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!C06WQ.LIZ.getValue().booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawCleanScreenViewModel?.changeRoomClear()  from = ");
        sb.append(from);
        sb.append("  ");
        sb.append(this.c);
        ALogger.i("ricardo_", StringBuilderCache.release(sb));
        if (!this.c) {
            return;
        }
        this.a.postValue(Boolean.TRUE);
    }

    public final void Zk1(View view) {
        if (C06WQ.LIZ.getValue().booleanValue() && view != null && view.getVisibility() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DrawCleanScreenViewModel?.changeRoomViewVisiable   ");
            sb.append(this.d.getValue());
            sb.append("    ");
            sb.append(this.c);
            ALogger.i("ricardo_", StringBuilderCache.release(sb));
            if (!this.c) {
                return;
            }
            view.setVisibility(8);
            NextLiveData<Boolean> nextLiveData = this.d;
            if (nextLiveData != null) {
                nextLiveData.observeForever(new AObjectS141S0100000_1(view, 3));
            }
        }
    }
}
