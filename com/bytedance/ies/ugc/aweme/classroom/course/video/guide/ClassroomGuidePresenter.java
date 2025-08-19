package com.bytedance.ies.ugc.aweme.classroom.course.video.guide;

import X.AbstractC374180Eez;
import X.AbstractC843410Ww4;
import X.C844120WxD;
import X.C844640Wy3;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes14.dex */
public final class ClassroomGuidePresenter extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public DuxBasicPanel f7616m;

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        AbstractC374180Eez.dl1(d0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.guide.ClassroomGuidePresenter$initComponent$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C844640Wy3) obj).LIZ;
            }
        }, false, false, null, new ClassroomGuidePresenter$initComponent$1$2(this, null), 62);
    }

    public final void v0(String str) {
        DuxBasicPanel duxBasicPanel = this.f7616m;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        C844120WxD.LJI(str, o0().Zk1());
    }
}
