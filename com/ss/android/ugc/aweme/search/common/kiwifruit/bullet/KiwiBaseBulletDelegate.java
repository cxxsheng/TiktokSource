package com.ss.android.ugc.aweme.search.common.kiwifruit.bullet;

import X.C0LX6;
import X.C404380Fmb;
import X.C877210YMq;
import X.C893510Yug;
import X.InterfaceC896270Yz8;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.absettings.AwemeJsonMapWriterExperiment;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class KiwiBaseBulletDelegate extends KiwiDefaultBulletContainer {
    public C893510Yug x;
    public InterfaceC896270Yz8 y;
    public Object z;

    @Override // X.InterfaceC893040Ytv
    public void LJIL(Class<?> bridge, JSONObject param) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer
    public final void LJFF() {
        InterfaceC896270Yz8 interfaceC896270Yz8 = this.y;
        if (interfaceC896270Yz8 != null) {
            interfaceC896270Yz8.M1();
        }
    }

    public Map<String, Object> LJIILIIL() {
        Configuration configuration;
        Pair[] pairArr = new Pair[2];
        int i = 0;
        pairArr[0] = TuplesKt.to("containerWidth", Integer.valueOf(UnitUtils.px2dp(UIUtils.getScreenWidth(this.a.getContext()))));
        Resources resources = SearchTool.LJ().getResources();
        if (resources != null) {
            configuration = resources.getConfiguration();
        } else {
            configuration = null;
        }
        if (configuration != null && configuration.orientation == 2) {
            i = 1;
        }
        pairArr[1] = TuplesKt.to("isLandscape", Integer.valueOf(i));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiDefaultBulletContainer
    public JSONObject LIZJ() throws JSONException {
        JSONObject jSONObjectLJIIJ;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (jSONObjectLJIIJ = iSearchBusinessServiceLIZIZ.LJIIJ(this.o, this.f)) != null) {
            jSONObjectLJIIJ.put("__isPreload", false);
            Lazy lazy = AwemeJsonMapWriterExperiment.LIZ;
            AwemeJsonMapWriterExperiment.LIZJ(new ALambdaS546S0200000_21(jSONObjectLJIIJ, this, 75));
            AwemeJsonMapWriterExperiment.LIZIZ(new ALambdaS546S0200000_21(jSONObjectLJIIJ, this, 76));
            jSONObjectLJIIJ.put("preIndex", -1);
            jSONObjectLJIIJ.put("scrollIndex", -1);
            jSONObjectLJIIJ.put("rank", this.d);
            jSONObjectLJIIJ.put("reactId", this.c);
            if (this.o != null) {
                jSONObjectLJIIJ.put("sessionid", String.valueOf(this.b));
            }
        } else {
            jSONObjectLJIIJ = null;
        }
        Object objFromJson = this.z;
        if (objFromJson != null) {
            if (!(objFromJson instanceof JSONObject)) {
                if (AwemeJsonMapWriterExperiment.LIZ()) {
                    objFromJson = C404380Fmb.LIZIZ(objFromJson);
                } else {
                    objFromJson = GsonUtil.fromJson(GsonUtil.toJson(objFromJson), (Class<Object>) Map.class);
                }
            }
            if (jSONObjectLJIIJ != null) {
                jSONObjectLJIIJ.put("log_data", objFromJson);
            }
        }
        for (Map.Entry<String, Object> entry : LJIILIIL().entrySet()) {
            if (jSONObjectLJIIJ != null) {
                jSONObjectLJIIJ.put(entry.getKey(), entry.getValue());
            }
        }
        if (jSONObjectLJIIJ == null) {
            return new JSONObject();
        }
        return jSONObjectLJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KiwiBaseBulletDelegate(C0LX6 itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
