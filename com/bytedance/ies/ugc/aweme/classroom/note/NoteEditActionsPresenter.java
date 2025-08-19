package com.bytedance.ies.ugc.aweme.classroom.note;

import X.AbstractC374180Eez;
import X.C0M03;
import X.C373940Eeb;
import X.C398410Fcy;
import Y.ACListenerS21S0200000_8;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditPageState;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditPageViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;

/* loaded from: classes54.dex */
public final class NoteEditActionsPresenter extends NoteEditBasePresenter {
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7632t;
    public final ViewModelLazy u = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C0M03.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);

    public final void y0() {
        boolean z = true;
        if (x0().hl1().getInputText().length() <= 0 && ((EzListViewModel) this.u.getValue()).getData().size() <= 0) {
            z = false;
        }
        if (this.f7632t != z) {
            x0().kl1(z);
            this.f7632t = z;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.note.NoteEditBasePresenter, X.AbstractC843410Ww4
    public final void s0(QModel qModel) throws JSONException {
        super.s0(qModel);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.u40);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.u5f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cqc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS21S0200000_8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 5));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cfl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS21S0200000_8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 6));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.btn_clear);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS21S0200000_8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.u41), new ACListenerS45S0100000_8(this, 1));
        NoteEditPageViewModel noteEditPageViewModelX0 = x0();
        AbstractC374180Eez.dl1(noteEditPageViewModelX0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditActionsPresenter$initComponent$5$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((NoteEditPageState) obj).isPublic());
            }
        }, false, false, null, new NoteEditActionsPresenter$initComponent$5$2(this, null), 62);
        AbstractC374180Eez.dl1(noteEditPageViewModelX0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditActionsPresenter$initComponent$5$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((NoteEditPageState) obj).getInputText();
            }
        }, false, false, null, new NoteEditActionsPresenter$initComponent$5$4(this, null), 62);
        C373940Eeb.LIZ(QPresenterKt.LIZ(this), Dispatchers.getMain().getImmediate(), AFLambdaS421S0000000_8.get$arr$(73), new NoteEditActionsPresenter$initComponent$7(this, null), 2);
        x0().kl1(false);
        HashMap<String, String> mapZk1 = o0().Zk1();
        C398410Fcy.LIZ("tag", "show", mapZk1);
        C398410Fcy.LIZ("clear", "show", mapZk1);
        C398410Fcy.LIZ("screenshot", "show", mapZk1);
    }
}
