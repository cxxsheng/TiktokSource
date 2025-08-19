package com.ss.android.ugc.aweme.socialnotice.session;

import X.AbstractC1859050yMu;
import X.AbstractC205131158k;
import X.C1069970dqC;
import X.C205139158s;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class InteractiveNoticeSession extends AbstractC205131158k {
    @Override // X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return "interactive_session";
    }

    @Override // X.AbstractC1859580yNl
    public final int LJJJJZ() {
        return 64;
    }

    @Override // X.AbstractC205131158k
    public final void LJJJLZIJ() {
    }

    @Override // X.AbstractC205131158k, X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: com.ss.android.ugc.aweme.socialnotice.session.InteractiveNoticeSession$createAction$1
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                if (i != 1 && i != 2) {
                    return;
                }
                C205139158s c205139158s = C205139158s.LIZIZ;
                this.LIZ.getClass();
                NoticeMobParams.Companion.getClass();
                NoticeMobParams noticeMobParams = new NoticeMobParams();
                noticeMobParams.put("notice_enter_notification_enter_method", "old_enter_log");
                c205139158s.LJJIJL(64, null, null, null, null, noticeMobParams, AFLambdaS339S0000000_41.get$arr$(640));
            }
        };
    }

    @Override // X.AbstractC205131158k, X.AbstractC1859050yMu
    public final void LJJIIZ() {
        super.LJJIIZ();
        LJJJJIZL(99995);
        LJJJJI(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1163bc));
        LJJIL(AppImageUri.parse(R.drawable.__res_0x7f080936));
    }

    @Override // X.AbstractC1859580yNl
    public final void LJJJLL(Object eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C1069970dqC.LIZ((EventMapBuilder) eventMapBuilder, LJJLI(), "notification_notice");
    }

    public InteractiveNoticeSession(int i, BaseNotice baseNotice) {
        super(i, baseNotice);
    }
}
