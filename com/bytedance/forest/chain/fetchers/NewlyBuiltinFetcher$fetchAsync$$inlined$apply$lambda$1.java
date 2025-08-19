package com.bytedance.forest.chain.fetchers;

import O.O;
import X.C526370Kds;
import X.InterfaceC1531120ppz;
import android.content.res.AssetManager;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class NewlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1 implements InterfaceC1531120ppz {
    public final /* synthetic */ NewlyBuiltinFetcher LIZ;
    public final /* synthetic */ C526370Kds LIZIZ;
    public final /* synthetic */ Uri LIZJ;

    @Override // X.InterfaceC1531120ppz
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1531120ppz
    public final InputStream provideInputStream() throws IOException {
        try {
            Uri uri = this.LIZJ;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            String scheme = uri.getScheme();
            if (scheme != null) {
                int iHashCode = scheme.hashCode();
                if (iHashCode != 3143036) {
                    if (iHashCode == 93121264 && scheme.equals("asset")) {
                        AssetManager assets = Forest.Companion.getApp().getAssets();
                        Uri uri2 = this.LIZJ;
                        Intrinsics.checkExpressionValueIsNotNull(uri2, "uri");
                        String path = uri2.getPath();
                        Intrinsics.checkExpressionValueIsNotNull(path, "uri.path");
                        return assets.open(StringsKt__StringsKt.removePrefix(path, (CharSequence) "/"));
                    }
                } else if (scheme.equals("file")) {
                    Uri uri3 = this.LIZJ;
                    Intrinsics.checkExpressionValueIsNotNull(uri3, "uri");
                    return new FileInputStream(new File(uri3.getPath()));
                }
            }
            new StringBuilder();
            throw new IOException(O.C(this.LIZJ.toString(), " is neither file nor asset"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.for2.cha5.fetchers.NewlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1", "provideInputStream", "java/lang/Exception", ProfileManager.VERSION);
            this.LIZ.getContext$forest_release().LJI.LIZIZ(6, ForestBuffer.TAG, true, e, "buildin_get_input_stream_error", new ALambdaS556S0200000_31(this, e, 9));
            return null;
        }
    }

    public NewlyBuiltinFetcher$fetchAsync$$inlined$apply$lambda$1(NewlyBuiltinFetcher newlyBuiltinFetcher, C526370Kds c526370Kds, Uri uri) {
        this.LIZ = newlyBuiltinFetcher;
        this.LIZIZ = c526370Kds;
        this.LIZJ = uri;
    }
}
