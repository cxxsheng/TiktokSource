package com.bytedance.bdp.app.miniapp.reader;

import X.C2222801BsR;
import X.C2222841BsV;
import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapp.ad.model.FlowAdState;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface ReaderEventListener {
    void LIZ(ViewType viewType, long j, int i, int i2, String str, String str2);

    void LIZIZ(float f, float f2);

    void LIZJ();

    void LIZLLL(String str, PageElement pageElement, FlowAdState flowAdState, Integer num, String str2);

    void LJ(String str, String str2, long j, PageElement pageElement, List<GeneralElement> list);

    void LJFF(String str, String str2, String str3, String str4, ViewState viewState, PageElement pageElement, C2222801BsR c2222801BsR, JSONObject jSONObject, Chapter.LockState lockState, String str5, Integer num);

    void LJI(String str, String str2, int i, ScrollChangeAction scrollChangeAction, boolean z);

    void LJII(String str, C2222841BsV c2222841BsV, C2222841BsV c2222841BsV2, RollingDirection rollingDirection);

    public enum RollingDirection {
        Head("head"),
        Tail("tail");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        RollingDirection(String str) {
            this.value = str;
        }
    }

    public enum ScrollChangeAction {
        ScrollStart("scrollStart"),
        ScrollEnd("scrollEnd");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ScrollChangeAction(String str) {
            this.value = str;
        }
    }

    public enum ViewState {
        WaitingForContentDetail("waitingForContentDetail"),
        ErrorPageShow("errorPageShow"),
        Normal(LiveAudienceAvatarConfig.DEFAULT),
        Block("block"),
        Resume("resume");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ViewState(String str) {
            this.value = str;
        }
    }

    public enum ViewType {
        Image("TTReaderImage"),
        Text("TTReaderText"),
        LynxCard("TTReaderLynxCard"),
        ErrPage("TTReaderErrorPage");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ViewType(String str) {
            this.value = str;
        }
    }
}
