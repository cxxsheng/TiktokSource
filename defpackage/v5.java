package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class v5 implements IContainerInstance {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ Context LIZIZ;
    public final /* synthetic */ View LIZJ;
    public final /* synthetic */ Uri LIZLLL;
    public final /* synthetic */ Function2<String, Object, Unit> LJ;

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final String bid() {
        return "webcast";
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final Context context() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final String sessionId() {
        return this.LIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final Uri uri() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final View view() {
        return this.LIZJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJ.invoke(eventName, obj);
    }

    public v5(String str, Context context, View view, Uri uri, Function2 function2) {
        this.LIZ = str;
        this.LIZIZ = context;
        this.LIZJ = view;
        this.LIZLLL = uri;
        this.LJ = function2;
    }
}
