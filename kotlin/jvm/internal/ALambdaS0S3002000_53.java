package kotlin.jvm.internal;

import android.os.Bundle;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.AlbumCallbackDsl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public class ALambdaS0S3002000_53 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3002000_53 aLambdaS0S3002000_53, Object obj) {
        AlbumCallbackDsl albumCallback = (AlbumCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(albumCallback, "$this$albumCallback");
        final String str = aLambdaS0S3002000_53.s1;
        final String str2 = aLambdaS0S3002000_53.s0;
        final String str3 = aLambdaS0S3002000_53.s2;
        final int i = aLambdaS0S3002000_53.i4;
        final int i2 = aLambdaS0S3002000_53.i3;
        albumCallback.onBundleTransient(new Function1<Bundle, Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.MvThemeServiceImpl$gotoSmartVideoAlbum$creation$1$4$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                Bundle bundle2 = bundle;
                Intrinsics.checkNotNullParameter(bundle2, "bundle");
                bundle2.putString("Key_mv_id", str);
                bundle2.putString("group_id", str2);
                bundle2.putString("key_template_name", str3);
                bundle2.putInt("key_template_source", i);
                bundle2.putInt("mv_type", i2);
                bundle2.putString("content_type", "ai_upload");
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3002000_53 aLambdaS0S3002000_53, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.albumCallback(new ALambdaS0S3002000_53(aLambdaS0S3002000_53.s1, aLambdaS0S3002000_53.s0, aLambdaS0S3002000_53.s2, aLambdaS0S3002000_53.i4, aLambdaS0S3002000_53.i3, 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3002000_53(String str, String str2, String str3, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.s1 = str;
        this.s0 = str2;
        this.s2 = str3;
        this.i4 = i;
        this.i3 = i2;
    }
}
