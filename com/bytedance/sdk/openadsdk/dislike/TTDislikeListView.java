package com.bytedance.sdk.openadsdk.dislike;

import X.C0XNL;
import X.C1254720ieB;
import X.C825380WJh;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeController;
import com.bytedance.sdk.openadsdk.api.b;
import com.bytedance.sdk.openadsdk.api.z;
import defpackage.v2;

/* loaded from: classes14.dex */
public class TTDislikeListView extends ListView {
    public TTDislikeController mDislikeController;
    public EventListener mOnItemClickBridge;
    public AdapterView.OnItemClickListener mOnItemClickListener;
    public AdapterView.OnItemClickListener mOnItemClickListenerInner;

    public boolean com_bytedance_sdk_openadsdk_dislike_TTDislikeListView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_sdk_openadsdk_dislike_TTDislikeListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void init() {
        INVOKESPECIAL_com_bytedance_sdk_openadsdk_dislike_TTDislikeListView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(this, this.mOnItemClickListenerInner);
    }

    public void setDislikeInfo(TTDislikeController tTDislikeController) {
        this.mDislikeController = tTDislikeController;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        if (onItemClickListener instanceof EventListener) {
            this.mOnItemClickBridge = (EventListener) onItemClickListener;
        } else {
            this.mOnItemClickListener = onItemClickListener;
        }
    }

    public TTDislikeListView(Context context) {
        super(context);
        this.mOnItemClickListenerInner = new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (TTDislikeListView.this.getAdapter() != null && TTDislikeListView.this.getAdapter().getItem(i) != null && (TTDislikeListView.this.getAdapter().getItem(i) instanceof FilterWord)) {
                    FilterWord filterWord = (FilterWord) TTDislikeListView.this.getAdapter().getItem(i);
                    if (!filterWord.hasSecondOptions()) {
                        TTDislikeController tTDislikeController = TTDislikeListView.this.mDislikeController;
                        if (tTDislikeController != null) {
                            tTDislikeController.onDislikeSelected(filterWord);
                        }
                        AdapterView.OnItemClickListener onItemClickListener = TTDislikeListView.this.mOnItemClickListener;
                        if (onItemClickListener != null) {
                            onItemClickListener.onItemClick(adapterView, view, i, j);
                        }
                        if (TTDislikeListView.this.mOnItemClickBridge != null) {
                            b bVarYv = b.yv();
                            bVarYv.yv(0, filterWord.getId());
                            bVarYv.yv(1, filterWord.getName());
                            ValueSet valueSetFo = bVarYv.fo();
                            EventListener eventListener = TTDislikeListView.this.mOnItemClickBridge;
                            z zVarYv = z.yv();
                            zVarYv.yv(valueSetFo);
                            eventListener.onEvent(0, zVarYv.fo());
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("adapter数据异常，必须为FilterWord");
            }
        };
        init();
    }

    public static void INVOKESPECIAL_com_bytedance_sdk_openadsdk_dislike_TTDislikeListView_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(ListView listView, AdapterView.OnItemClickListener onItemClickListener) {
        if (onItemClickListener != null && C1254720ieB.LIZIZ) {
            onItemClickListener = new C825380WJh(onItemClickListener);
        }
        super.setOnItemClickListener(onItemClickListener);
    }

    public TTDislikeListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOnItemClickListenerInner = new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (TTDislikeListView.this.getAdapter() != null && TTDislikeListView.this.getAdapter().getItem(i) != null && (TTDislikeListView.this.getAdapter().getItem(i) instanceof FilterWord)) {
                    FilterWord filterWord = (FilterWord) TTDislikeListView.this.getAdapter().getItem(i);
                    if (!filterWord.hasSecondOptions()) {
                        TTDislikeController tTDislikeController = TTDislikeListView.this.mDislikeController;
                        if (tTDislikeController != null) {
                            tTDislikeController.onDislikeSelected(filterWord);
                        }
                        AdapterView.OnItemClickListener onItemClickListener = TTDislikeListView.this.mOnItemClickListener;
                        if (onItemClickListener != null) {
                            onItemClickListener.onItemClick(adapterView, view, i, j);
                        }
                        if (TTDislikeListView.this.mOnItemClickBridge != null) {
                            b bVarYv = b.yv();
                            bVarYv.yv(0, filterWord.getId());
                            bVarYv.yv(1, filterWord.getName());
                            ValueSet valueSetFo = bVarYv.fo();
                            EventListener eventListener = TTDislikeListView.this.mOnItemClickBridge;
                            z zVarYv = z.yv();
                            zVarYv.yv(valueSetFo);
                            eventListener.onEvent(0, zVarYv.fo());
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("adapter数据异常，必须为FilterWord");
            }
        };
        init();
    }

    public static boolean com_bytedance_sdk_openadsdk_dislike_TTDislikeListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TTDislikeListView tTDislikeListView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(tTDislikeListView.com_bytedance_sdk_openadsdk_dislike_TTDislikeListView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, tTDislikeListView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.dis1.TTDislikeListView", "com_bytedance_sdk_openadsdk_dislike_TTDislikeListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TTDislikeListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOnItemClickListenerInner = new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.TTDislikeListView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                if (TTDislikeListView.this.getAdapter() != null && TTDislikeListView.this.getAdapter().getItem(i2) != null && (TTDislikeListView.this.getAdapter().getItem(i2) instanceof FilterWord)) {
                    FilterWord filterWord = (FilterWord) TTDislikeListView.this.getAdapter().getItem(i2);
                    if (!filterWord.hasSecondOptions()) {
                        TTDislikeController tTDislikeController = TTDislikeListView.this.mDislikeController;
                        if (tTDislikeController != null) {
                            tTDislikeController.onDislikeSelected(filterWord);
                        }
                        AdapterView.OnItemClickListener onItemClickListener = TTDislikeListView.this.mOnItemClickListener;
                        if (onItemClickListener != null) {
                            onItemClickListener.onItemClick(adapterView, view, i2, j);
                        }
                        if (TTDislikeListView.this.mOnItemClickBridge != null) {
                            b bVarYv = b.yv();
                            bVarYv.yv(0, filterWord.getId());
                            bVarYv.yv(1, filterWord.getName());
                            ValueSet valueSetFo = bVarYv.fo();
                            EventListener eventListener = TTDislikeListView.this.mOnItemClickBridge;
                            z zVarYv = z.yv();
                            zVarYv.yv(valueSetFo);
                            eventListener.onEvent(0, zVarYv.fo());
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("adapter数据异常，必须为FilterWord");
            }
        };
        init();
    }
}
