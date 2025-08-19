package com.ss.android.ugc.aweme.aggregation.component;

import X.C1075890dzk;
import X.C1318760kJT;
import X.C1655810t56;
import X.InterfaceC1653480t1L;
import Y.AObjectS170S0100000_33;
import android.os.Message;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StoryImageItemComponent extends BaseStoryItemComponent implements WeakHandler.IHandler {

    /* renamed from: m, reason: collision with root package name */
    public final WeakHandler f8531m;
    public boolean n;
    public final Lazy o;

    @Override // X.InterfaceC1652680t03
    public final int getViewHolderType() {
        return 10;
    }

    @Override // com.ss.android.ugc.aweme.aggregation.component.BaseStoryItemComponent, X.InterfaceC1652680t03
    public final void onViewHolderSelected(int i) {
        super.onViewHolderSelected(i);
        this.d.sH0(this.g);
    }

    @Override // com.ss.android.ugc.aweme.aggregation.component.BaseStoryItemComponent
    public final void LJFF(Fragment fragment) {
        QLiveData<C1075890dzk> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.LJFF(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.h;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.T) != null) {
            qLiveData2.observe(fragment, new AObjectS170S0100000_33(this, 49));
        }
        C1655810t56 c1655810t56 = this.i;
        if (c1655810t56 != null && (qLiveData = c1655810t56.b) != null) {
            qLiveData.observe(fragment, new AObjectS170S0100000_33(this, 50));
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        QLiveData<Pair<Float, String>> qLiveData;
        String aid;
        QLiveData<C1075890dzk> qLiveData2;
        String aid2 = null;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 101) {
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            if (fFloatValue == 100.0f) {
                QmiHandler.removeMessages2(this.f8531m, 101);
                Aweme aweme = this.g;
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                C1075890dzk c1075890dzk = new C1075890dzk("on_play_completed", aid2);
                LJI(c1075890dzk);
                C1655810t56 c1655810t56 = this.i;
                if (c1655810t56 != null && (qLiveData2 = c1655810t56.b) != null) {
                    qLiveData2.setValue(c1075890dzk);
                }
                C1318760kJT c1318760kJT = this.f;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(c1075890dzk, "key_story_event");
                    return;
                }
                return;
            }
            FeedItemFragmentVM feedItemFragmentVM = this.h;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.v2) != null) {
                Float fValueOf = Float.valueOf(fFloatValue);
                Aweme aweme2 = this.g;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                qLiveData.setValue(new Pair<>(fValueOf, aid));
            }
            C1318760kJT c1318760kJT2 = this.f;
            if (c1318760kJT2 != null) {
                c1318760kJT2.bl1(Float.valueOf(fFloatValue), "video_progress");
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 101;
            messageObtain.obj = Float.valueOf(fFloatValue + ((Number) ((Pair) this.o.getValue()).getFirst()).floatValue());
            this.f8531m.sendMessageDelayed(messageObtain, ((Number) ((Pair) this.o.getValue()).getSecond()).longValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryImageItemComponent(VideoViewHolderProducerParams params, InterfaceC1653480t1L interfaceC1653480t1L) {
        super(params, interfaceC1653480t1L);
        Intrinsics.checkNotNullParameter(params, "params");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "StoryImageItemComponent_<init>_mHandler");
        this.f8531m = weakHandler;
        this.o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS840S0100000_9(this, 15));
    }
}
