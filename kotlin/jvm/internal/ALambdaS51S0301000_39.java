package kotlin.jvm.internal;

import X.AbstractC19782212Lh;
import X.C2469309fE;
import android.util.Base64;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.download.ai.AiUserPortraitUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.util.ArrayList;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS51S0301000_39 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S0301000_39 aLambdaS51S0301000_39, Object obj) throws BadPaddingException, JSONException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        PrivateKey privateKey;
        AbstractC19782212Lh abstractC19782212Lh = (AbstractC19782212Lh) obj;
        String str2 = ((C2469309fE) abstractC19782212Lh.LIZ).b;
        if (str2 != null && str2.length() > 0 && (str = ((C2469309fE) abstractC19782212Lh.LIZ).a) != null && str.length() > 0) {
            byte[] bArrDecode = Base64.decode(((C2469309fE) abstractC19782212Lh.LIZ).b, 2);
            KeyPair keyPair = (KeyPair) aLambdaS51S0301000_39.l0;
            String str3 = null;
            if (keyPair != null) {
                privateKey = keyPair.getPrivate();
            } else {
                privateKey = null;
            }
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(2, privateKey);
                byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
                if (bArrDoFinal != null) {
                    int i = aLambdaS51S0301000_39.i3;
                    JSONObject jSONObject = (JSONObject) aLambdaS51S0301000_39.l2;
                    String str4 = ((C2469309fE) abstractC19782212Lh.LIZ).a;
                    Charset charset = Charsets.UTF_8;
                    String str5 = new String(bArrDoFinal, charset);
                    if (str4 != null) {
                        try {
                            byte[] bArrDecode2 = Base64.decode(str4, 2);
                            byte[] bytes = str5.getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
                            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
                            String strSubstring = str5.substring(0, cipher2.getBlockSize());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            byte[] bytes2 = strSubstring.getBytes(charset);
                            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                            cipher2.init(2, secretKeySpec, new IvParameterSpec(bytes2));
                            byte[] bArrDoFinal2 = cipher2.doFinal(bArrDecode2);
                            Intrinsics.checkNotNull(bArrDoFinal2);
                            str3 = new String(bArrDoFinal2, charset);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.aes1", "aedec1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (str3 != null) {
                        GameCPLogger.LIZJ("explain_card_calculate_trigger_predict", "用户画像数据解密成功");
                        JSONObject jSONObject2 = new JSONObject(str3);
                        JSONObject jSONObject3 = AiUserPortraitUtils.LIZ;
                        if (1 == i) {
                            if (AiUserPortraitUtils.LJFF && AiUserPortraitUtils.LJI) {
                                AiUserPortraitUtils.LIZLLL.put(AiUserPortraitUtils.LIZIZ(jSONObject), jSONObject2);
                            } else {
                                AiUserPortraitUtils.LIZIZ = jSONObject2;
                            }
                        } else if (2 == i) {
                            AiUserPortraitUtils.LIZ = jSONObject2;
                        } else if (3 == i) {
                            AiUserPortraitUtils.LJ = jSONObject2;
                        } else if (4 == i) {
                            AiUserPortraitUtils.LIZJ.put(AiUserPortraitUtils.LIZIZ(jSONObject), jSONObject2);
                        }
                        jSONObject.put("is_new_tag", ProfileManager.VERSION);
                        jSONObject.put("tag_data_new", jSONObject2);
                    } else {
                        GameCPLogger.LIZJ("explain_card_calculate_trigger_predict", "用户画像数据解密失败");
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.com.ut.rs", "dec1d", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        ((Function1) aLambdaS51S0301000_39.l1).invoke((JSONObject) aLambdaS51S0301000_39.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS51S0301000_39 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS51S0301000_39.invoke$0(kotlin.jvm.internal.ALambdaS51S0301000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S0301000_39(KeyPair keyPair, KeyPair keyPair2, Function1<? super JSONObject, Unit> function1, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l0 = keyPair;
        this.l1 = keyPair2;
        this.l2 = function1;
        this.i3 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S0301000_39(Long l, Long l2, CommentReplyListView commentReplyListView, ArrayList<CommentReplyDetail> arrayList, int i) {
        super(1);
        this.$t = i;
        this.l1 = l;
        this.l2 = l2;
        this.l0 = commentReplyListView;
        this.i3 = arrayList;
    }
}
