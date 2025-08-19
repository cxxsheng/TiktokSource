package com.ss.android.ugc.aweme.challenge.service;

import X.C0U4W;
import X.C2359691HIm;
import X.InterfaceC2359741HIr;
import android.content.Context;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.challenge.recommend.LocalHashTagDataSource;
import com.ss.android.ugc.aweme.challenge.recommend.RequestCancelException;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final class HashTagMainServiceImpl implements IHashTagMainService {
    public static volatile HashTagMainServiceImpl LIZ;

    public static HashTagMainServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (HashTagMainServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HashTagMainServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.challenge.service.IHashTagMainService
    public final C0U4W LIZ() {
        return new C0U4W() { // from class: X.18TW
            @Override // X.C0U4W
            public final C0U4P LIZJ() {
                return new LocalHashTagDataSource();
            }

            @Override // X.C0U4W
            public final void LJFF() {
                ((LinkedHashMap) C18RP.LIZ).clear();
            }

            @Override // X.C0U4W
            public final C2244551CmQ<?, ?> LIZIZ() {
                C2244551CmQ<C18RT, InterfaceC21612719bO> c2244551CmQ = new C2244551CmQ<C18RT, InterfaceC21612719bO>() { // from class: X.19bN
                    @Override // X.C2244551CmQ
                    public final void showLoading() {
                        InterfaceC21612719bO interfaceC21612719bO = (InterfaceC21612719bO) this.mView;
                        if (interfaceC21612719bO != null) {
                            interfaceC21612719bO.LLIIIILZ();
                        }
                    }

                    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
                    public final void onSuccess() {
                        SearchSugChallengeList searchSugChallengeList;
                        InterfaceC21612719bO interfaceC21612719bO;
                        super.onSuccess();
                        T t2 = this.mModel;
                        if (t2 != 0 && (searchSugChallengeList = (SearchSugChallengeList) t2.getData()) != null && (interfaceC21612719bO = (InterfaceC21612719bO) this.mView) != null) {
                            interfaceC21612719bO.jx(searchSugChallengeList);
                        }
                    }

                    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
                    public final void onFailed(Exception exc) {
                        InterfaceC21612719bO interfaceC21612719bO = (InterfaceC21612719bO) this.mView;
                        if (interfaceC21612719bO != null) {
                            interfaceC21612719bO.Ab(exc);
                        }
                    }
                };
                c2244551CmQ.bindModel(new C0G80<SearchSugChallengeList>() { // from class: X.18RT
                    public int a;
                    public C18RU b;
                    public String c;

                    @Override // X.C0G80
                    public final boolean checkParams(Object... params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (params.length == 2) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList] */
                    @Override // X.C0G80
                    public final void handleData(SearchSugChallengeList searchSugChallengeList) {
                        String imprId;
                        SearchSugChallengeList searchSugChallengeList2 = searchSugChallengeList;
                        if (searchSugChallengeList2 != 0) {
                            this.mData = searchSugChallengeList2;
                            C18RO c18roLIZ = C18RP.LIZ(this.c);
                            c18roLIZ.LIZIZ();
                            LogPbBean logPbBeanLJJLIIIJLJLI = searchSugChallengeList2.LJJLIIIJLJLI();
                            if (logPbBeanLJJLIIIJLJLI != null) {
                                imprId = logPbBeanLJJLIIIJLJLI.getImprId();
                            } else {
                                imprId = null;
                            }
                            C18RO c18ro = C18RN.LIZ;
                            if (!Intrinsics.areEqual(c18roLIZ, c18ro)) {
                                c18roLIZ.LJII = imprId;
                            }
                            int size = 0;
                            c18roLIZ.LIZJ(0);
                            int i = searchSugChallengeList2.error_code;
                            if (!Intrinsics.areEqual(c18roLIZ, c18ro)) {
                                c18roLIZ.LJI = i;
                            }
                            if (!CollectionUtils.isEmpty(searchSugChallengeList2.getItems())) {
                                size = C0G0D.LIZ(searchSugChallengeList2.getItems()).size();
                            }
                            if (!Intrinsics.areEqual(c18roLIZ, c18ro)) {
                                c18roLIZ.LJIIIIZZ = size;
                            }
                            c18roLIZ.LIZ();
                        }
                    }

                    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
                    public final void handleMsg(Message msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        int i = msg.what;
                        if (i != this.a) {
                            QmiHandler.removeMessages2(this.mHandler, i);
                            return;
                        }
                        Object obj = msg.obj;
                        if (obj instanceof Exception) {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
                            Throwable th = (Throwable) obj;
                            if (th.getMessage() != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("challenge search failed, message:");
                                sb.append(th.getMessage());
                                ToolsLogUtil.LIZIZ(StringBuilderCache.release(sb));
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("challenge search failed, stack trace:");
                            sb2.append(Log.getStackTraceString(th));
                            ToolsLogUtil.LIZIZ(StringBuilderCache.release(sb2));
                            C18RO c18roLIZ = C18RP.LIZ(this.c);
                            c18roLIZ.LIZIZ();
                            c18roLIZ.LIZJ(1);
                            c18roLIZ.LIZ();
                        }
                        if (!(msg.obj instanceof RequestCancelException)) {
                            super.handleMsg(msg);
                        }
                    }

                    @Override // X.C0G80
                    public final boolean sendRequest(Object... params) throws JSONException {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!super.sendRequest(params[0], params[1])) {
                            return false;
                        }
                        Object obj = params[0];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj;
                        this.c = str;
                        C18RP.LIZIZ(str, str, "challenge_sug");
                        this.a = (this.a + 1) % 10;
                        C18RU c18ru = this.b;
                        if (c18ru != null) {
                            c18ru.d = true;
                        }
                        this.b = new C18RU(this, params);
                        C1008460cEz.LIZIZ().LIZ(this.mHandler, this.b, this.a);
                        return true;
                    }
                });
                return c2244551CmQ;
            }

            @Override // X.C0U4W
            public final C0U4J LIZLLL(C0U4N data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new C0U4J(data.LIZLLL) { // from class: X.12i8
                    public final C19871012i9 LIZ;

                    {
                        this.LIZ = c19871012i9;
                    }

                    @Override // X.C0U4J
                    public final void LIZ(int i, Context context) {
                        String str;
                        HashMap map = new HashMap();
                        map.put("topic_order", Integer.valueOf(i + 1));
                        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                        c19810812WhLIZ.LIZ = "launch_ad";
                        c19810812WhLIZ.LIZIZ = "click";
                        c19810812WhLIZ.LJIIIZ(MiPushMessage.KEY_TOPIC);
                        C19871012i9 c19871012i9 = this.LIZ;
                        Long lValueOf = null;
                        if (c19871012i9 != null) {
                            str = c19871012i9.LIZJ;
                        } else {
                            str = null;
                        }
                        c19810812WhLIZ.LJIIIIZZ(str);
                        C19871012i9 c19871012i92 = this.LIZ;
                        if (c19871012i92 != null) {
                            lValueOf = Long.valueOf(c19871012i92.LIZ);
                        }
                        c19810812WhLIZ.LIZJ(lValueOf);
                        c19810812WhLIZ.LIZ(map);
                        c19810812WhLIZ.LJIIJ(context);
                    }

                    @Override // X.C0U4J
                    public final void LIZIZ(int i, Context context) {
                        String str;
                        HashMap map = new HashMap();
                        map.put("topic_order", Integer.valueOf(i + 1));
                        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                        c19810812WhLIZ.LIZ = "launch_ad";
                        c19810812WhLIZ.LIZIZ = "show";
                        c19810812WhLIZ.LJIIIZ(MiPushMessage.KEY_TOPIC);
                        C19871012i9 c19871012i9 = this.LIZ;
                        Long lValueOf = null;
                        if (c19871012i9 != null) {
                            str = c19871012i9.LIZJ;
                        } else {
                            str = null;
                        }
                        c19810812WhLIZ.LJIIIIZZ(str);
                        C19871012i9 c19871012i92 = this.LIZ;
                        if (c19871012i92 != null) {
                            lValueOf = Long.valueOf(c19871012i92.LIZ);
                        }
                        c19810812WhLIZ.LIZJ(lValueOf);
                        c19810812WhLIZ.LIZ(map);
                        c19810812WhLIZ.LJIIJ(context);
                    }
                };
            }

            @Override // X.C0U4W
            @Deprecated(message = "废弃")
            public final C0U39 LIZ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return (C0U39) ViewModelProviders.of(fragment).get(C18RM.class);
            }

            @Override // X.C0U4W
            public final C0U39 LJ(FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
                return (C0U39) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).singleCreationService().getViewModelProviderCompat(fragmentActivity).get(C18RM.class);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.challenge.service.IHashTagMainService
    public final InterfaceC2359741HIr LIZIZ() {
        return C2359691HIm.LIZ;
    }
}
