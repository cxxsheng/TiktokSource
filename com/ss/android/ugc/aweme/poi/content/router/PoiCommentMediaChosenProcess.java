package com.ss.android.ugc.aweme.poi.content.router;

import X.C0QLQ;
import X.C1002310c54;
import X.C1883160yzn;
import X.C688270QsQ;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class PoiCommentMediaChosenProcess implements C0QLQ {
    public final Activity a;
    public InterfaceC679930Qey b;
    public final Lazy c;

    @Override // X.C0QLQ
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0QLQ
    public final void quit() {
    }

    public final void LJ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("update_status", 0);
        jSONObject.put("enter_from", C688270QsQ.LIZ);
        C1002310c54.LIZLLL("poi_comment_image_transfer_edit_status", jSONObject);
    }

    public PoiCommentMediaChosenProcess(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 401));
    }

    public final void LJFF(final List<String> list) {
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        if (this.a.isFinishing()) {
            return;
        }
        if (this.b == null) {
            Activity activity = this.a;
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            String str = (String) this.c.getValue();
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = str;
            c1883160yzn.LJFF = new DialogInterface.OnShowListener() { // from class: X.08GG
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    longRef.element = System.currentTimeMillis();
                }
            };
            c1883160yzn.LJ = new DialogInterface.OnDismissListener() { // from class: X.0IEz
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    Ref.LongRef longRef2 = longRef;
                    List<String> list2 = list;
                    jSONObject.put("duration", System.currentTimeMillis() - longRef2.element);
                    jSONObject.put("pic_cnt", list2.size());
                    C1002310c54.LIZLLL("poi_comment_album_enter_edit", jSONObject);
                }
            };
            this.b = CreativeStyleProgressFactory.LIZ(activity, 1525, creativeStyleProgressBuilder);
        }
        InterfaceC679930Qey interfaceC679930Qey = this.b;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0075 A[Catch: all -> 0x011b, TryCatch #0 {all -> 0x011b, blocks: (B:3:0x0007, B:5:0x0018, B:6:0x001c, B:8:0x0022, B:10:0x003d, B:12:0x0043, B:13:0x0047, B:14:0x004b, B:15:0x0050, B:17:0x0061, B:19:0x0065, B:21:0x006b, B:22:0x006f, B:24:0x0075, B:25:0x0079, B:27:0x007f, B:28:0x0083, B:30:0x0089, B:31:0x008d, B:33:0x009d, B:35:0x00a3, B:36:0x00a7, B:49:0x00c5, B:51:0x00cb, B:53:0x00d1, B:55:0x00d6, B:57:0x00dc, B:59:0x00e2, B:60:0x00e5, B:62:0x00eb, B:64:0x00f1, B:68:0x00fa), top: B:75:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f A[Catch: all -> 0x011b, TryCatch #0 {all -> 0x011b, blocks: (B:3:0x0007, B:5:0x0018, B:6:0x001c, B:8:0x0022, B:10:0x003d, B:12:0x0043, B:13:0x0047, B:14:0x004b, B:15:0x0050, B:17:0x0061, B:19:0x0065, B:21:0x006b, B:22:0x006f, B:24:0x0075, B:25:0x0079, B:27:0x007f, B:28:0x0083, B:30:0x0089, B:31:0x008d, B:33:0x009d, B:35:0x00a3, B:36:0x00a7, B:49:0x00c5, B:51:0x00cb, B:53:0x00d1, B:55:0x00d6, B:57:0x00dc, B:59:0x00e2, B:60:0x00e5, B:62:0x00eb, B:64:0x00f1, B:68:0x00fa), top: B:75:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089 A[Catch: all -> 0x011b, TryCatch #0 {all -> 0x011b, blocks: (B:3:0x0007, B:5:0x0018, B:6:0x001c, B:8:0x0022, B:10:0x003d, B:12:0x0043, B:13:0x0047, B:14:0x004b, B:15:0x0050, B:17:0x0061, B:19:0x0065, B:21:0x006b, B:22:0x006f, B:24:0x0075, B:25:0x0079, B:27:0x007f, B:28:0x0083, B:30:0x0089, B:31:0x008d, B:33:0x009d, B:35:0x00a3, B:36:0x00a7, B:49:0x00c5, B:51:0x00cb, B:53:0x00d1, B:55:0x00d6, B:57:0x00dc, B:59:0x00e2, B:60:0x00e5, B:62:0x00eb, B:64:0x00f1, B:68:0x00fa), top: B:75:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d A[Catch: all -> 0x011b, TryCatch #0 {all -> 0x011b, blocks: (B:3:0x0007, B:5:0x0018, B:6:0x001c, B:8:0x0022, B:10:0x003d, B:12:0x0043, B:13:0x0047, B:14:0x004b, B:15:0x0050, B:17:0x0061, B:19:0x0065, B:21:0x006b, B:22:0x006f, B:24:0x0075, B:25:0x0079, B:27:0x007f, B:28:0x0083, B:30:0x0089, B:31:0x008d, B:33:0x009d, B:35:0x00a3, B:36:0x00a7, B:49:0x00c5, B:51:0x00cb, B:53:0x00d1, B:55:0x00d6, B:57:0x00dc, B:59:0x00e2, B:60:0x00e5, B:62:0x00eb, B:64:0x00f1, B:68:0x00fa), top: B:75:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf A[PHI: r2 r9 r11
      0x00bf: PHI (r2v5 com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation) = 
      (r2v4 com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation)
      (r2v9 com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation)
     binds: [B:43:0x00bc, B:26:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r9v2 java.util.List<java.lang.String>) = (r9v1 java.util.List<java.lang.String>), (r9v5 java.util.List<java.lang.String>) binds: [B:43:0x00bc, B:26:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r11v1 boolean) = (r11v0 boolean), (r11v4 boolean) binds: [B:43:0x00bc, B:26:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d6 A[Catch: all -> 0x011b, TryCatch #0 {all -> 0x011b, blocks: (B:3:0x0007, B:5:0x0018, B:6:0x001c, B:8:0x0022, B:10:0x003d, B:12:0x0043, B:13:0x0047, B:14:0x004b, B:15:0x0050, B:17:0x0061, B:19:0x0065, B:21:0x006b, B:22:0x006f, B:24:0x0075, B:25:0x0079, B:27:0x007f, B:28:0x0083, B:30:0x0089, B:31:0x008d, B:33:0x009d, B:35:0x00a3, B:36:0x00a7, B:49:0x00c5, B:51:0x00cb, B:53:0x00d1, B:55:0x00d6, B:57:0x00dc, B:59:0x00e2, B:60:0x00e5, B:62:0x00eb, B:64:0x00f1, B:68:0x00fa), top: B:75:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @Override // X.C0QLQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Intent r22) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.content.router.PoiCommentMediaChosenProcess.LIZ(android.content.Intent):void");
    }
}
