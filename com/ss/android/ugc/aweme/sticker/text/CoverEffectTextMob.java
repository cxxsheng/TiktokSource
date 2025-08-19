package com.ss.android.ugc.aweme.sticker.text;

import X.C711560Rot;
import X.InterfaceC743950T0c;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS7S1101100_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CoverEffectTextMob implements InterfaceC743950T0c {
    public final EditReportModel LIZ;
    public final EditContextModel LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public final EventMapBuilder LJIILIIL() {
        String creationId;
        String shootWay;
        String contentSource;
        String photoSource;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        EditContextModel editContextModel = this.LIZIZ;
        String contentType = null;
        if (editContextModel != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
        EditReportModel editReportModel = this.LIZ;
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        EditReportModel editReportModel2 = this.LIZ;
        if (editReportModel2 != null) {
            contentSource = editReportModel2.getContentSource();
        } else {
            contentSource = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_source", contentSource);
        String str = this.LIZLLL;
        if (str == null) {
            EditReportModel editReportModel3 = this.LIZ;
            if (editReportModel3 != null) {
                contentType = editReportModel3.getContentType();
            }
        } else {
            contentType = str;
        }
        eventMapBuilderNewBuilder.appendParam("content_type", contentType);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZJ);
        EditReportModel editReportModel4 = this.LIZ;
        if (editReportModel4 == null || (photoSource = editReportModel4.getPhotoSource()) == null) {
            photoSource = "";
        }
        eventMapBuilderNewBuilder.appendParam("photo_source", photoSource);
        eventMapBuilderNewBuilder.appendParam("is_multi_content", this.LJ);
        return eventMapBuilderNewBuilder;
    }

    @Override // X.InterfaceC743950T0c
    public final void LIZJ(int i) {
        CreativeMonitorExperiment.LJII("select_text_color", new ALambdaS121S0101000_17(this, i, 12));
    }

    @Override // X.InterfaceC743950T0c
    public final void LIZLLL(int i) {
        CreativeMonitorExperiment.LJII("select_text_style", new ALambdaS121S0101000_17(this, i, 13));
    }

    @Override // X.InterfaceC743950T0c
    public final void LIZ(C711560Rot params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("edit_cover_text", new ALambdaS490S0200000_17(this, params, 99));
    }

    @Override // X.InterfaceC743950T0c
    public final void LIZIZ(C711560Rot params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("cancel_cover_edit", new ALambdaS490S0200000_17(this, params, 97));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJ(C711560Rot params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("save_cover_edit", new ALambdaS490S0200000_17(this, params, 100));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJI(C711560Rot params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("complete_cover_text", new ALambdaS490S0200000_17(this, params, 98));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJII(String font) {
        Intrinsics.checkNotNullParameter(font, "font");
        CreativeMonitorExperiment.LJII("select_text_font", new ALambdaS142S1100000_17(this, font, 28));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJIIIIZZ(String alignStr) {
        Intrinsics.checkNotNullParameter(alignStr, "alignStr");
        CreativeMonitorExperiment.LJII("select_text_paragraph", new ALambdaS142S1100000_17(this, alignStr, 27));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJIIIZ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("click_cover_tab", new ALambdaS142S1100000_17(this, tabName, 25));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJIIJJI(String textId) {
        Intrinsics.checkNotNullParameter(textId, "textId");
        CreativeMonitorExperiment.LJII("cover_text_reset", new ALambdaS142S1100000_17(this, textId, 26));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJIIL(C711560Rot params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("select_cover_text_type", new ALambdaS490S0200000_17(this, params, 101));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJFF(int i, long j, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        CreativeMonitorExperiment.LJII("add_cover_text", new ALambdaS7S1101100_17(this, i, title, j, 0));
    }

    @Override // X.InterfaceC743950T0c
    public final void LJIIJ(int i, long j, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        CreativeMonitorExperiment.LJII("show_cover_text_words", new ALambdaS7S1101100_17(this, i, title, j, 1));
    }

    public CoverEffectTextMob(EditReportModel editReportModel, EditContextModel editContextModel, String enterFrom, String str, Integer num) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = editReportModel;
        this.LIZIZ = editContextModel;
        this.LIZJ = enterFrom;
        this.LIZLLL = str;
        this.LJ = num;
    }
}
