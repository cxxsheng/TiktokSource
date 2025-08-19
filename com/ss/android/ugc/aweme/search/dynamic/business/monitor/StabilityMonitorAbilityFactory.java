package com.ss.android.ugc.aweme.search.dynamic.business.monitor;

import X.AbstractC892640YtH;
import android.net.Uri;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.dynamic.api.model.IDynamicServerData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class StabilityMonitorAbilityFactory implements ISearchDynamicAbility.IFactory {
    public static volatile StabilityMonitorAbilityFactory LIZ;

    public static StabilityMonitorAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (StabilityMonitorAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new StabilityMonitorAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final String getName() {
        return "StabilityMonitorAbility";
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final int getScope() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility.IFactory
    public final ISearchDynamicAbility create() {
        return new AbstractC892640YtH() { // from class: X.0Ywd
            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return "StabilityMonitorAbility";
            }

            public final C894810Ywm LJIILL() {
                InterfaceC893540Yuj interfaceC893540Yuj;
                String queryParameter;
                String str;
                String str2;
                Integer num;
                Integer numValueOf;
                AnnieXLynxModel annieXLynxModel;
                Uri originalUri;
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null && (interfaceC893540Yuj = dynamicCardContextLJIIJJI.l) != null) {
                    int currentSessionId = interfaceC893540Yuj.getCurrentSessionId();
                    C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(currentSessionId);
                    if (c0yd0LIZIZ == null) {
                        return new C894810Ywm();
                    }
                    DynamicPatch dynamicPatch = c0yd0LIZIZ.LIZ;
                    Integer numValueOf2 = null;
                    if ((dynamicPatch instanceof SearchDynamicPatch) && dynamicPatch != null) {
                        C894810Ywm c894810Ywm = new C894810Ywm();
                        C893960YvP c893960YvP = this.b;
                        if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null && (originalUri = annieXLynxModel.getOriginalUri()) != null) {
                            queryParameter = originalUri.getQueryParameter("channel");
                        } else {
                            queryParameter = null;
                        }
                        C1532150pre c1532150pre = C1532150pre.LJ;
                        c1532150pre.getClass();
                        Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), queryParameter);
                        ItemMobParam itemMobParam = c0yd0LIZIZ.LIZLLL;
                        if (itemMobParam != null) {
                            str = itemMobParam.LJIIL;
                        } else {
                            str = null;
                        }
                        c894810Ywm.LJIIJ(str);
                        ItemMobParam itemMobParam2 = c0yd0LIZIZ.LIZLLL;
                        if (itemMobParam2 != null) {
                            str2 = itemMobParam2.LJFF;
                        } else {
                            str2 = null;
                        }
                        c894810Ywm.LJIIJJI(str2);
                        c894810Ywm.LJIIIZ(dynamicPatch.getSchema());
                        c894810Ywm.LJIIL(Integer.valueOf(currentSessionId));
                        C893960YvP c893960YvP2 = this.b;
                        if (c893960YvP2 != null) {
                            num = (Integer) C889670YoU.LIZIZ(c893960YvP2, "position");
                        } else {
                            num = null;
                        }
                        c894810Ywm.LJII(num);
                        c894810Ywm.LJFF(String.valueOf(latestChannelVersion));
                        ItemMobParam itemMobParam3 = c0yd0LIZIZ.LIZLLL;
                        if (itemMobParam3 != null) {
                            numValueOf = Integer.valueOf(itemMobParam3.LJJIJLIJ);
                        } else {
                            numValueOf = null;
                        }
                        c894810Ywm.LJ(numValueOf);
                        ItemMobParam itemMobParam4 = c0yd0LIZIZ.LIZLLL;
                        if (itemMobParam4 != null) {
                            numValueOf2 = Integer.valueOf(itemMobParam4.LJJIL);
                        }
                        c894810Ywm.LJI(numValueOf2);
                        return c894810Ywm;
                    }
                    return new C894810Ywm();
                }
                return new C894810Ywm();
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                Object objLIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadUriSuccess: pos=");
                C893960YvP c893960YvP = this.b;
                if (c893960YvP != null) {
                    objLIZIZ = C889670YoU.LIZIZ(c893960YvP, "position");
                } else {
                    objLIZIZ = null;
                }
                sb.append(objLIZIZ);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                Object objLIZIZ;
                Uri originalUri;
                LynxView lynxView;
                String typeName;
                int i;
                String queryParameter;
                AnnieXLynxModel annieXLynxModel;
                IDynamicServerData iDynamicServerData;
                AnnieXLynxModel annieXLynxModel2;
                Lazy lazy = SearchTool.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx load error! position=");
                C893960YvP c893960YvP = this.b;
                String queryParameter2 = null;
                if (c893960YvP != null) {
                    objLIZIZ = C889670YoU.LIZIZ(c893960YvP, "position");
                } else {
                    objLIZIZ = null;
                }
                sb.append(objLIZIZ);
                sb.append('\n');
                sb.append(str);
                SearchTool.LJIILL(StringBuilderCache.release(sb));
                C893960YvP c893960YvP2 = this.b;
                if (c893960YvP2 != null && (annieXLynxModel2 = c893960YvP2.LIZ) != null) {
                    originalUri = annieXLynxModel2.getOriginalUri();
                } else {
                    originalUri = null;
                }
                InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                if (interfaceC889820YojLJIIJ != null) {
                    lynxView = interfaceC889820YojLJIIJ.getLynxView();
                } else {
                    lynxView = null;
                }
                C894820Ywn c894820Ywn = new C894820Ywn();
                c894820Ywn.LIZIZ("card");
                C893960YvP c893960YvP3 = this.b;
                if (c893960YvP3 == null || (iDynamicServerData = c893960YvP3.LIZIZ) == null || (typeName = iDynamicServerData.getTypeName()) == null) {
                    typeName = "";
                }
                c894820Ywn.LJ(typeName);
                c894820Ywn.LJFF("lynx card load fail");
                if (str == null) {
                    str = "";
                }
                c894820Ywn.LIZLLL(str);
                c894820Ywn.LIZJ(-1);
                C893960YvP c893960YvP4 = this.b;
                if (c893960YvP4 != null && (annieXLynxModel = c893960YvP4.LIZ) != null && annieXLynxModel.isSSR()) {
                    i = 1;
                } else {
                    i = 0;
                }
                c894820Ywn.LJI(i);
                StringBuilder sb2 = StringBuilderCache.get();
                if (originalUri != null) {
                    queryParameter = originalUri.getQueryParameter("channel");
                } else {
                    queryParameter = null;
                }
                sb2.append(queryParameter);
                sb2.append('/');
                if (originalUri != null) {
                    queryParameter2 = originalUri.getQueryParameter("bundle");
                }
                sb2.append(queryParameter2);
                c894820Ywn.LJII(StringBuilderCache.release(sb2));
                C2291071EfG.LIZJ(lynxView, c894820Ywn, LJIILL());
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                Object objLIZIZ;
                String msg;
                String msg2;
                String str;
                Integer numLIZJ;
                String url;
                Boolean boolValueOf;
                Boolean boolValueOf2;
                String msg3;
                String strOptString;
                LynxView lynxView;
                IDynamicServerData iDynamicServerData;
                C893570Yum c893570Yum;
                C893570Yum c893570Yum2;
                AnnieXLynxModel annieXLynxModel;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedError pos: ");
                C893960YvP c893960YvP = this.b;
                Integer numValueOf = null;
                if (c893960YvP != null) {
                    objLIZIZ = C889670YoU.LIZIZ(c893960YvP, "position");
                } else {
                    objLIZIZ = null;
                }
                sb.append(objLIZIZ);
                sb.append("  msg:");
                if (lynxError != null) {
                    msg = lynxError.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                StringBuilderCache.release(sb);
                if (lynxError != null) {
                    msg2 = lynxError.getMsg();
                } else {
                    msg2 = null;
                }
                Throwable th = new Throwable(msg2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReceivedError: ");
                Pair[] pairArr = new Pair[5];
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null) {
                    str = dynamicCardContextLJIIJJI.d;
                } else {
                    str = null;
                }
                pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, str);
                C893960YvP c893960YvP2 = this.b;
                if (c893960YvP2 != null) {
                    numLIZJ = C889660YoT.LIZJ(c893960YvP2);
                } else {
                    numLIZJ = null;
                }
                pairArr[1] = TuplesKt.to("position", numLIZJ);
                C893960YvP c893960YvP3 = this.b;
                if (c893960YvP3 != null && (annieXLynxModel = c893960YvP3.LIZ) != null) {
                    url = annieXLynxModel.getUrl();
                } else {
                    url = null;
                }
                pairArr[2] = TuplesKt.to("prevSchema", url);
                DynamicCardContext dynamicCardContextLJIIJJI2 = LJIIJJI();
                if (dynamicCardContextLJIIJJI2 != null && (c893570Yum2 = dynamicCardContextLJIIJJI2.j) != null) {
                    boolValueOf = Boolean.valueOf(c893570Yum2.LIZ);
                } else {
                    boolValueOf = null;
                }
                pairArr[3] = TuplesKt.to("hasPendingJS", boolValueOf);
                DynamicCardContext dynamicCardContextLJIIJJI3 = LJIIJJI();
                if (dynamicCardContextLJIIJJI3 != null && (c893570Yum = dynamicCardContextLJIIJJI3.j) != null) {
                    boolValueOf2 = Boolean.valueOf(c893570Yum.LIZLLL);
                } else {
                    boolValueOf2 = null;
                }
                pairArr[4] = TuplesKt.to("useAsync", boolValueOf2);
                sb2.append(MapsKt__MapsKt.mutableMapOf(pairArr));
                Ensure.ensureNotReachHereWithLogType("SearchDynamic", th, StringBuilderCache.release(sb2));
                if (lynxError != null && C015B.LIZIZ.contains(Integer.valueOf(lynxError.getErrorCode()))) {
                    return;
                }
                C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
                if (lynxError != null) {
                    msg3 = lynxError.getMsg();
                } else {
                    msg3 = null;
                }
                JSONObject jsonObject = c1192580h1x.jsonObject(msg3);
                JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("user_define_info");
                C893960YvP c893960YvP4 = this.b;
                if (c893960YvP4 == null || (iDynamicServerData = c893960YvP4.LIZIZ) == null || (strOptString = iDynamicServerData.getTypeName()) == null) {
                    strOptString = "";
                }
                String strOptString2 = jsonObject.optString("error", jsonObject.optString("throwable"));
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String strOptString3 = "card";
                String strOptString4 = "catch error";
                if (jSONObjectOptJSONObject != null) {
                    strOptString3 = jSONObjectOptJSONObject.optString("error_category", "card");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    strOptString = jSONObjectOptJSONObject.optString("error_position", strOptString);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    strOptString4 = jSONObjectOptJSONObject.optString(PushMessageHelper.ERROR_TYPE, "catch error");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    strOptString2 = jSONObjectOptJSONObject.optString("error_desc", strOptString2);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                }
                InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                if (interfaceC889820YojLJIIJ != null) {
                    lynxView = interfaceC889820YojLJIIJ.getLynxView();
                } else {
                    lynxView = null;
                }
                C894820Ywn c894820Ywn = new C894820Ywn();
                c894820Ywn.LIZIZ(strOptString3);
                c894820Ywn.LJ(strOptString);
                c894820Ywn.LJFF(strOptString4);
                c894820Ywn.LIZLLL(strOptString2);
                if (lynxError != null) {
                    numValueOf = Integer.valueOf(lynxError.getErrorCode());
                }
                c894820Ywn.LIZJ(numValueOf);
                C894810Ywm c894810YwmLJIILL = LJIILL();
                c894810YwmLJIILL.LIZLLL(jSONObjectOptJSONObject);
                C2291071EfG.LIZJ(lynxView, c894820Ywn, c894810YwmLJIILL);
            }
        };
    }
}
