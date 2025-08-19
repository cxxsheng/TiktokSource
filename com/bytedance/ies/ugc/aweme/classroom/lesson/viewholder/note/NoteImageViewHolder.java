package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note;

import X.C0XNL;
import X.C20792016Hr;
import X.C842420WuT;
import X.C843850Wwm;
import X.C844080Wx9;
import Y.ACListenerS21S0200000_8;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public final class NoteImageViewHolder extends C842420WuT<NoteImageViewItem> {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public boolean g;

    public NoteImageViewHolder() {
        super(R.layout.__res_0x7f0d06ab);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 68));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 66));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 67));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 69));
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onBind(Object obj, int i, List list) {
        NoteImageViewItem item = (NoteImageViewItem) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) this.c.getValue()).getHierarchy();
        RoundingParams roundingParams = genericDraweeHierarchy.getRoundingParams();
        if (roundingParams == null) {
            roundingParams = new RoundingParams();
            roundingParams.setCornersRadius(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        genericDraweeHierarchy.setRoundingParams(roundingParams);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(item.LIZ);
        lightenImageRequestBuilderLoad.into((SmartImageView) this.c.getValue());
        lightenImageRequestBuilderLoad.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.d.getValue(), new ACListenerS21S0200000_8(this, item, 2));
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(item.LIZIZ);
        linkedHashMap.put("note_page", "note_edit");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.c.getValue(), new View.OnClickListener() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewHolder.onBind.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view) throws JSONException {
                String simpleName;
                JSONObject jSONObject;
                EzListViewModel ezListViewModel = (EzListViewModel) NoteImageViewHolder.this.e.getValue();
                if (ezListViewModel != null) {
                    NoteImageViewHolder noteImageViewHolder = NoteImageViewHolder.this;
                    Map<String, String> map = linkedHashMap;
                    List data = ezListViewModel.getData().getData();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = data.iterator();
                    while (it.hasNext()) {
                        Object value = ((NoteImageViewItem) it.next()).LJ.getValue();
                        if (value != null) {
                            arrayList.add(value);
                        }
                    }
                    C20792016Hr c20792016Hr = C20792016Hr.LIZ;
                    Context context = noteImageViewHolder.getContext();
                    int adapterPosition = noteImageViewHolder.getAdapterPosition();
                    ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(noteImageViewHolder, 70);
                    ALambdaS839S0100000_8 aLambdaS839S0100000_82 = new ALambdaS839S0100000_8(noteImageViewHolder, 71);
                    c20792016Hr.getClass();
                    C20792016Hr.LIZ(context, arrayList, adapterPosition, aLambdaS839S0100000_8, aLambdaS839S0100000_82, map);
                    long size = arrayList.size();
                    long adapterPosition2 = noteImageViewHolder.getAdapterPosition() + 1;
                    HashMap<String, String> mapZk1 = noteImageViewHolder.getRootViewModel().Zk1();
                    Long lValueOf = Long.valueOf(size);
                    Long lValueOf2 = Long.valueOf(adapterPosition2);
                    try {
                        if (mapZk1 != null) {
                            jSONObject = new JSONObject(mapZk1);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        if (lValueOf != null) {
                            jSONObject.put("all_num", lValueOf.longValue());
                        }
                        jSONObject.put("note_page", "note_edit");
                        if (lValueOf2 != null) {
                            jSONObject.put("rank_num", lValueOf2.longValue());
                        }
                        C843850Wwm.LIZIZ("ep_note_picture_zoom_in", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.mob.h.epn1", "lepnot4pic1zoin", "org/json/JSONException", ProfileManager.VERSION);
                        C844080Wx9.LIZIZ("ClassroomMob", "error in logEpNotePictureZoomIn " + e.getLocalizedMessage());
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cla.les.vie.note.NoteImageViewHolder$onBind$3", "com_bytedance_ies_ugc_aweme_classroom_lesson_viewholder_note_NoteImageViewHolder$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
