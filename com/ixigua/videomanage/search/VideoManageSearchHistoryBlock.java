package com.ixigua.videomanage.search;

import X.C0XNL;
import X.C1350120l83;
import X.C1350130l84;
import X.C1350140l85;
import X.InterfaceC1350190l8A;
import Y.ACListenerS41S0100000_3;
import Y.ATListenerS634S0100000_28;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.collection.RenamedLruCache;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public class VideoManageSearchHistoryBlock extends FrameLayout {
    public RelativeLayout a;
    public RecyclerView b;
    public C1350140l85 c;
    public final List<String> d;

    public List<String> getList() {
        getHistoryWord();
        List<String> list = this.d;
        if (list == null) {
            return null;
        }
        return list;
    }

    public void getHistoryWord() {
        List listLIZ = C1350120l83.LIZ();
        C1350140l85 c1350140l85 = this.c;
        c1350140l85.b.clear();
        c1350140l85.b.addAll(listLIZ);
        c1350140l85.notifyDataSetChanged();
        this.c.notifyDataSetChanged();
    }

    public void setListener(InterfaceC1350190l8A interfaceC1350190l8A) {
        this.c.c = interfaceC1350190l8A;
    }

    public final void LIZ(String str) {
        RenamedLruCache<String, Object> renamedLruCache = C1350120l83.LIZ;
        if (!TextUtils.isEmpty(str)) {
            C1350120l83.LIZ.put(str, str);
            final C1350130l84 c1350130l84 = new C1350130l84();
            c1350130l84.LIZIZ(C1350120l83.LIZ());
            TransmitHandler transmitHandler = C1350120l83.LIZIZ;
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            transmitHandler.postDelayed(new Runnable() { // from class: X.0l86
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1345760l11.LIZ().LIZIZ(GsonProtectorUtils.toJson(new Gson(), c1350130l84));
                }
            }, 1000L);
        }
        getHistoryWord();
        UIUtils.setViewVisibility(this.a, 0);
        UIUtils.setViewVisibility(this.b, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public VideoManageSearchHistoryBlock(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4438, this);
        this.a = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hte);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w_e_res_0x7f0a97de);
        this.b = recyclerView;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new ATListenerS634S0100000_28(this, 12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w_c_res_0x7f0a97dc), new ACListenerS41S0100000_3(this, 448));
        this.b.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.c = new C1350140l85(getContext(), arrayList);
        this.b.setItemViewCacheSize(0);
        this.b.setAdapter(this.c);
        getHistoryWord();
    }
}
