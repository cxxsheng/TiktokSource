package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C21577819Px;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class FeedBottomVideoCutSameModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomVideoCutSameModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_AND_GUEST_STATE;
    }

    public FeedBottomVideoCutSameModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.0kVA
            public C1326020kVB s;

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final boolean LJJJJLL() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.ConstTextInverse;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final boolean LJJLI() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJ() {
                super.LJJJJ();
                this.s = null;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final String LJJJJLI() {
                return BottomBarName.VIDEO_CUT_TEMPLATE.getNameValue();
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                C1326020kVB c1326020kVB = this.s;
                if (c1326020kVB == null) {
                    return;
                }
                IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
                Context context = getQContext().context();
                long j = c1326020kVB.LIZ;
                int i = c1326020kVB.LJI;
                String str = c1326020kVB.LIZJ;
                String str2 = c1326020kVB.LJ;
                String str3 = c1326020kVB.LJFF;
                String eventType = LJJIZ().getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                iFamiliarVideoCutServiceLJIJJ.LJIIZILJ(context, j, i, str, str2, str3, eventType, LJJIJLIJ());
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() throws JSONException {
                String groupIdForMob;
                C1326020kVB c1326020kVB = this.s;
                if (c1326020kVB == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_install", FamiliarVideoCutServiceImpl.LJIJJ().LJIILJJIL(getQContext().context()) ? 1 : 0);
                jSONObject.put("video_type_id", c1326020kVB.LJI);
                jSONObject.put("template_id", c1326020kVB.LIZ);
                jSONObject.put("author_id", c1326020kVB.LJFF);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null) {
                    groupIdForMob = awemeLJJIJLIJ.getGroupIdForMob();
                } else {
                    groupIdForMob = null;
                }
                jSONObject.put("item_id", groupIdForMob);
                jSONObject.put("status", "success");
                jSONObject.put("enter_from", LJJIZ().getEventType());
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("lv_bar_template_match_info_show", jSONObject, "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVideoCutSamePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVideoCutSamePresenter", "mobShowRealImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJJL(QModel qModel) {
                this.g = LJJIZ().getAweme();
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                List<StandardBarInfoStruct> list;
                Object obj;
                Object next;
                C1326020kVB c1326020kVB;
                String str;
                String str2;
                UrlModel urlModel;
                String str3;
                Intrinsics.checkNotNullParameter(view, "view");
                super.LJJJIL(view, qModel);
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (list = awemeLJJIJLIJ.standardBarInfoList) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        obj = null;
                        if (it.hasNext()) {
                            next = it.next();
                            StandardBarInfoStruct standardBarInfoStruct = (StandardBarInfoStruct) next;
                            if (standardBarInfoStruct.standardBarId == 1 && standardBarInfoStruct.bizScene == 8) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    StandardBarInfoStruct standardBarInfoStruct2 = (StandardBarInfoStruct) next;
                    if (standardBarInfoStruct2 != null) {
                        try {
                            str = standardBarInfoStruct2.id;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee363", "c", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                obj = objCreateFailure;
                            }
                            c1326020kVB = (C1326020kVB) obj;
                            if (c1326020kVB == null) {
                                return;
                            }
                        }
                        if (str != null) {
                            long j = Long.parseLong(str);
                            String str4 = standardBarInfoStruct2.title;
                            if (str4 != null && (str2 = standardBarInfoStruct2.text) != null && (urlModel = standardBarInfoStruct2.iconUrl) != null && (str3 = standardBarInfoStruct2.extra) != null) {
                                JSONObject jSONObject = new JSONObject(str3);
                                String strOptString = jSONObject.optString("author_id");
                                String strOptString2 = jSONObject.optString("template_cover");
                                String strOptString3 = jSONObject.optString("video_type_id");
                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                int i = Integer.parseInt(strOptString3);
                                if (str4.length() != 0 && str2.length() != 0) {
                                    Intrinsics.checkNotNull(strOptString);
                                    if (strOptString.length() != 0) {
                                        Intrinsics.checkNotNull(strOptString2);
                                        if (strOptString2.length() != 0) {
                                            c1326020kVB = new C1326020kVB(j, str4, str2, urlModel, strOptString2, strOptString, i);
                                            this.s = c1326020kVB;
                                            getQuery().LJIL(R.id.kj8, new ALambdaS912S0100000_28(c1326020kVB, 123));
                                            getQuery().LJIIJ(R.id.kk0).LJJIII(c1326020kVB.LIZIZ);
                                            getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(0);
                                            getQuery().LJIIJ(R.id.z0q).LJJIII(c1326020kVB.LIZJ);
                                            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.z0k);
                                            asyncQueryLJIIJ.LJJIJLIJ(0);
                                            asyncQueryLJIIJ.LJIILIIL(R.drawable.__res_0x7f0813e6);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        List<StandardBarInfoStruct> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        QUIModuleBusinessScene qUIModuleBusinessScene = QUIModuleBusinessScene.UNINITIALIZE;
        if (!Intrinsics.areEqual(eventType, "video_cut_template_aweme_detail") && (list = aweme.standardBarInfoList) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                StandardBarInfoStruct standardBarInfoStruct = (StandardBarInfoStruct) it.next();
                if (standardBarInfoStruct.standardBarId == 1 && standardBarInfoStruct.bizScene == 8) {
                    if (!Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), aweme.getAuthorUid())) {
                        return 0;
                    }
                }
            }
        }
        return 8;
    }
}
