package com.bytedance.ies.ugc.aweme.classroom.course.video.speed;

import X.AbstractC374180Eez;
import X.C840910Ws2;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS7S0300000_6;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayerLayerVisibilityState;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class FullScreenSpeedPanelPresenter extends BaseFullScreenPanelPresenter {
    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter
    public final int C0() {
        return R.layout.__res_0x7f0d06cb;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter
    public final int z0() {
        return R.layout.__res_0x7f0d06c3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<Float, DuxTextView> E0() {
        HashMap<Float, DuxTextView> map = new HashMap<>();
        map.put(Float.valueOf(2.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qrf));
        map.put(Float.valueOf(1.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ti__res_0x7f0a808f));
        map.put(Float.valueOf(1.25f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ti_));
        map.put(Float.valueOf(1.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ti9));
        map.put(Float.valueOf(0.75f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ti__res_0x7f0a8091));
        return map;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter
    public final void y0() {
        HashMap<Float, DuxTextView> mapE0 = E0();
        Collection<DuxTextView> collectionValues = mapE0.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            it.next();
            synchronized (C840910Ws2.LIZJ()) {
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0xb_res_0x7f0aaf25);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS19S0200000_6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 66));
        Set<Float> setKeySet = mapE0.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (Float f : setKeySet) {
            DuxTextView duxTextView = mapE0.get(f);
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, f, 21));
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.course.video.base.BaseFullScreenPanelPresenter, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        AbstractC374180Eez.dl1(x0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.speed.FullScreenSpeedPanelPresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((PlayerLayerVisibilityState) obj).isSpeedPanelShow());
            }
        }, false, false, null, new FullScreenSpeedPanelPresenter$initComponent$1$2(this, null), 60);
    }
}
