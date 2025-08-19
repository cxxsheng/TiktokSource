package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.widgets;

import X.C0XNL;
import X.C1034400cup;
import Y.ACListenerS25S0300000_24;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfPublicGroupSelectData;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BatchOperationChooseView extends LinearLayout {
    public Map<Integer, View> a;
    public final List<Object> b;
    public final List<C1034400cup> c;
    public Function0<Unit> d;
    public Function0<Unit> e;

    public final Function0<Unit> getOnMoreClickListener() {
        return this.d;
    }

    public final Function0<Unit> getOnSelectStateChangedListener() {
        return this.e;
    }

    public final void setOnMoreClickListener(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setOnSelectStateChangedListener(Function0<Unit> function0) {
        this.e = function0;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.bat3.wid.BatchOperationChooseView", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_batchoperation_widgets_BatchOperationChooseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(List selected) {
        boolean z;
        Long selectTime;
        Object next;
        Intrinsics.checkNotNullParameter(selected, "selected");
        Iterator it = ((ArrayList) this.c).iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            C1034400cup c1034400cup = (C1034400cup) it.next();
            Iterator it2 = selected.iterator();
            while (true) {
                selectTime = null;
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((SelfPublicGroupSelectData) next).getConversationId(), c1034400cup.LIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SelfPublicGroupSelectData selfPublicGroupSelectData = (SelfPublicGroupSelectData) next;
            if (selfPublicGroupSelectData == null) {
                z = false;
            }
            c1034400cup.LIZLLL = z;
            if (selfPublicGroupSelectData != null) {
                selectTime = selfPublicGroupSelectData.getSelectTime();
            }
            c1034400cup.LJ = selectTime;
        }
        ImageView imageView = (ImageView) LIZ(R.id.ky0);
        if (selected.size() != ((ArrayList) this.c).size()) {
            z = false;
        }
        imageView.setSelected(z);
        RecyclerView.Adapter adapter = ((RecyclerView) LIZ(R.id.l8__res_0x7f0a525f)).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatchOperationChooseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = new ArrayList();
        this.c = new ArrayList();
        View.inflate(context, R.layout.__res_0x7f0d1cb3, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.xno), new ACListenerS61S0100000_24(this, 0));
        ((RecyclerView) LIZ(R.id.l8__res_0x7f0a525f)).setLayoutManager(new LinearLayoutManager(context, 0, false));
        ((RecyclerView) LIZ(R.id.l8__res_0x7f0a525f)).setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: X.0csq
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return ((ArrayList) this.a.b).size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                return ((ArrayList) this.a.b).get(i) instanceof C1034400cup ? 1 : 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i == 1) {
                    View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d1a26, null);
                    Intrinsics.checkNotNull(viewInflate);
                    C1033160csp c1033160csp = new C1033160csp(viewInflate);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS25S0300000_24(viewInflate, c1033160csp, this.a, 0));
                    return c1033160csp;
                }
                final View viewInflate2 = View.inflate(parent.getContext(), R.layout.__res_0x7f0d1ba0, null);
                Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
                RecyclerView.ViewHolder viewHolder = new RecyclerView.ViewHolder(viewInflate2) { // from class: X.0csr
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewInflate2);
                        Intrinsics.checkNotNullParameter(viewInflate2, "itemView");
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS40S0100000_2(this.a, 0));
                return viewHolder;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                int i2;
                float f;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (holder instanceof C1033160csp) {
                    C1033160csp c1033160csp = (C1033160csp) holder;
                    if (c1033160csp != null) {
                        Object obj = ((ArrayList) this.a.b).get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting.FansGroupSelectableItem");
                        C1034400cup data = (C1034400cup) obj;
                        Intrinsics.checkNotNullParameter(data, "data");
                        c1033160csp.a = data;
                        FrescoLoadParams frescoLoadParams = new FrescoLoadParams((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1033160csp.itemView, R.id.bck));
                        frescoLoadParams.setCallerId("cause_FansGroupSelectableViewHolder");
                        frescoLoadParams.LIZLLL = data.LIZIZ;
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1033160csp.itemView, R.id.bck)).setSelected(data.LIZLLL);
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1033160csp.itemView, R.id.ky0);
                        if (data.LIZLLL) {
                            i2 = 0;
                        } else {
                            i2 = 4;
                        }
                        imageView.setVisibility(i2);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1033160csp.itemView, R.id.bck);
                        if (data.LIZLLL) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(f);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1033160csp.itemView, R.id.j9l)).setText(data.LIZJ);
                        return;
                    }
                    return;
                }
                if (!(holder instanceof C1033180csr)) {
                    return;
                }
                holder.getClass();
                FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.bck));
                frescoLoadParams2.LJ = R.drawable.im_ic_im_more_light;
                frescoLoadParams2.setCallerId("cause_FansGroupBtnMoreViewHolder");
                ImFrescoHelper.loadFresco(frescoLoadParams2);
            }
        });
    }

    public final void LIZIZ(int i, List totalItemList, boolean z) {
        int i2;
        List listSubList;
        Intrinsics.checkNotNullParameter(totalItemList, "totalItemList");
        View viewLIZ = LIZ(R.id.xnq);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        viewLIZ.setVisibility(i2);
        ((ImageView) LIZ(R.id.ky0)).setSelected(false);
        Iterator it = totalItemList.iterator();
        while (it.hasNext()) {
            ((C1034400cup) it.next()).LIZLLL = true;
        }
        ((ImageView) LIZ(R.id.ky0)).setSelected(true);
        ((ArrayList) this.b).clear();
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(totalItemList);
        List<Object> list = this.b;
        if (totalItemList.size() > i) {
            listSubList = totalItemList.subList(0, i);
        } else {
            listSubList = totalItemList;
        }
        ((ArrayList) list).addAll(listSubList);
        if (totalItemList.size() > i) {
            ((ArrayList) this.b).add(new Object() { // from class: X.0css
            });
        }
        RecyclerView.Adapter adapter = ((RecyclerView) LIZ(R.id.l8__res_0x7f0a525f)).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
