package com.ttreader.tthtmlparser.dyreader;

import X.C21749519xS;
import X.C2222871BsY;
import X.C2223231Bt8;
import X.InterfaceC2223151Bt0;
import X.InterfaceC2223161Bt1;
import X.InterfaceC2223171Bt2;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.ttreader.tthtmlparser.dyreader.TTEpubDefinition;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes43.dex */
public class JavaResourceCallback {
    public final IResourceCallback callback_;
    public final long instance_;
    public C2222871BsY resource_manager_;
    public TTEpubParagraphElement paragraph_element = new TTEpubParagraphElement(this.resource_manager_);
    public Typeface fallback_font = Typeface.DEFAULT;
    public final HashMap<String, InterfaceC2223161Bt1> run_delegate_cache_ = new HashMap<>();

    private native long CreateInstance();

    private native void DestroyInstance(long j);

    public IResourceCallback GetCallback() {
        return this.callback_;
    }

    public long GetInstance() {
        return this.instance_;
    }

    public void OnParseStart() {
        this.callback_.OnParseStart();
    }

    public void OnParserFinished() {
        this.callback_.OnParserFinished();
    }

    public void finalize() throws Throwable {
        super.finalize();
        DestroyInstance(this.instance_);
    }

    public void SetFallbackFont(Typeface typeface) {
        this.fallback_font = typeface;
    }

    public void SetResourceManager(C2222871BsY c2222871BsY) {
        this.resource_manager_ = c2222871BsY;
        this.paragraph_element = new TTEpubParagraphElement(c2222871BsY);
    }

    private TTEpubDefinition.Color ReadColor(C21749519xS c21749519xS) {
        return new TTEpubDefinition.Color(TTEpubDefinition.ColorType.values()[c21749519xS.LIZIZ()], c21749519xS.readInt());
    }

    public JavaResourceCallback(IResourceCallback iResourceCallback) {
        if (iResourceCallback != null) {
            this.callback_ = iResourceCallback;
            this.instance_ = CreateInstance();
            return;
        }
        throw new NullPointerException("resource callback initial with null object");
    }

    public byte[] FetchData(byte[] bArr) throws IOException {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        try {
            String strLIZ = c21749519xS.LIZ();
            String strLIZ2 = c21749519xS.LIZ();
            int i = c21749519xS.readInt();
            TTEpubDefinition.ResourceType resourceType = TTEpubDefinition.ResourceType.kDefault;
            if (i == 1) {
                resourceType = TTEpubDefinition.ResourceType.kCss;
            }
            return this.callback_.FetchResourceData(strLIZ, strLIZ2, resourceType);
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public byte[] FetchFootnote(byte[] bArr) throws IOException {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            InterfaceC2223171Bt2 interfaceC2223171Bt2FetchFootnoteInfo = this.callback_.FetchFootnoteInfo(c21749519xS.LIZ(), c21749519xS.LIZ());
            dataOutputStream.writeInt(this.resource_manager_.LIZ(interfaceC2223171Bt2FetchFootnoteInfo));
            dataOutputStream.writeInt(interfaceC2223171Bt2FetchFootnoteInfo.GetStyle().ordinal());
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] NotifyParagraphElement(byte[] bArr) {
        this.paragraph_element.reset();
        try {
            this.paragraph_element.ReadFromStream(new C21749519xS(new ByteArrayInputStream(bArr)));
        } catch (IOException e) {
            this.callback_.onCallbackError(e);
        }
        this.callback_.NotifyParagraphElement(this.paragraph_element);
        return this.paragraph_element.toByteArray();
    }

    public void ReportParserErrorMsgs(byte[] bArr) throws IOException {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        try {
            int i = c21749519xS.readInt();
            if (i > 0) {
                ArrayList<TTEpubParserErrorMsg> arrayList = new ArrayList<>();
                int i2 = 0;
                do {
                    TTEpubParserErrorMsg tTEpubParserErrorMsg = new TTEpubParserErrorMsg();
                    tTEpubParserErrorMsg.error_id = c21749519xS.readInt();
                    tTEpubParserErrorMsg.error_msg = c21749519xS.LIZ();
                    arrayList.add(tTEpubParserErrorMsg);
                    i2++;
                } while (i2 < i);
                this.callback_.ReportParserErrorMsgs(arrayList);
            }
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public byte[] FetchInlineAd(byte[] bArr) throws IOException {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            String strLIZ = c21749519xS.LIZ();
            int i = c21749519xS.readInt();
            int i2 = c21749519xS.readInt();
            int i3 = c21749519xS.readInt();
            HashMap map = new HashMap();
            for (int i4 = 0; i4 < i3; i4++) {
                map.put(c21749519xS.LIZ(), c21749519xS.LIZ());
            }
            WriteRunDelegate(this.callback_.FetchInlineAd(strLIZ, map, i, i2), dataOutputStream);
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] FetchLink(byte[] bArr) throws IOException {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            InterfaceC2223151Bt0 interfaceC2223151Bt0FetchLinkInfo = this.callback_.FetchLinkInfo(c21749519xS.LIZ());
            if (interfaceC2223151Bt0FetchLinkInfo != null) {
                dataOutputStream.writeInt(this.resource_manager_.LIZIZ(interfaceC2223151Bt0FetchLinkInfo));
                dataOutputStream.writeInt(interfaceC2223151Bt0FetchLinkInfo.GetStyle().ordinal());
            } else {
                dataOutputStream.writeInt(-1);
                dataOutputStream.writeInt(-1);
            }
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public float[] FetchSize(byte[] bArr) {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        float[] fArr = {0.0f, 0.0f};
        try {
            C2223231Bt8 c2223231Bt8FetchSize = FetchSize(c21749519xS.LIZ(), c21749519xS.LIZ(), new TTEpubDefinition.ResourceAttributes());
            if (c2223231Bt8FetchSize != null) {
                fArr[0] = TTEpubUtils.Px2Dp(c2223231Bt8FetchSize.LIZ);
                fArr[1] = TTEpubUtils.Px2Dp(c2223231Bt8FetchSize.LIZIZ);
                return fArr;
            }
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return fArr;
    }

    public byte[] FetchDelegate(byte[] bArr) throws IOException {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            int i = c21749519xS.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                TTEpubDefinition.ResourceAttributes resourceAttributes = new TTEpubDefinition.ResourceAttributes();
                String strLIZ = c21749519xS.LIZ();
                String strLIZ2 = c21749519xS.LIZ();
                float fDp2Px = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                float fDp2Px2 = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                float fDp2Px3 = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                float fDp2Px4 = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                resourceAttributes.isFootnote = c21749519xS.readBoolean();
                resourceAttributes.fontSize = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                resourceAttributes.isClickable = c21749519xS.readBoolean();
                resourceAttributes.isInline = c21749519xS.readBoolean();
                resourceAttributes.isFloatElement = c21749519xS.readBoolean();
                resourceAttributes.isNinePatch = c21749519xS.readBoolean();
                resourceAttributes.fontAscent = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                resourceAttributes.fontDescent = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                resourceAttributes.isBackgroundImg = c21749519xS.readBoolean();
                resourceAttributes.objectFit = TTEpubDefinition.TomatoObjectFit.values()[c21749519xS.LIZJ()];
                resourceAttributes.verticalAlign = TTEpubDefinition.VerticalAlign.values()[c21749519xS.LIZJ()];
                resourceAttributes.tintColor = ReadColor(c21749519xS);
                resourceAttributes.imageFilter = TTEpubDefinition.ImageFilter.values()[c21749519xS.LIZJ()];
                resourceAttributes.scaleType = TTEpubDefinition.ScaleType.values()[c21749519xS.LIZJ()];
                resourceAttributes.maxWidth = fDp2Px3;
                resourceAttributes.maxHeight = fDp2Px4;
                resourceAttributes.originHeight = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                resourceAttributes.originWidth = TTEpubUtils.Dp2Px(c21749519xS.readFloat());
                WriteRunDelegate(this.callback_.FetchRunDelegate(strLIZ, strLIZ2, resourceAttributes, new C2223231Bt8(fDp2Px, fDp2Px2)), dataOutputStream);
            }
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: IOException -> 0x0083, TryCatch #0 {IOException -> 0x0083, blocks: (B:3:0x000b, B:5:0x0015, B:7:0x001a, B:10:0x0021, B:12:0x0026, B:14:0x002b, B:16:0x0034, B:18:0x004b, B:19:0x0058, B:20:0x005b, B:22:0x0063, B:23:0x006c, B:25:0x007a, B:27:0x007e, B:13:0x0029, B:8:0x001d), top: B:31:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d A[Catch: IOException -> 0x0083, TryCatch #0 {IOException -> 0x0083, blocks: (B:3:0x000b, B:5:0x0015, B:7:0x001a, B:10:0x0021, B:12:0x0026, B:14:0x002b, B:16:0x0034, B:18:0x004b, B:19:0x0058, B:20:0x005b, B:22:0x0063, B:23:0x006c, B:25:0x007a, B:27:0x007e, B:13:0x0029, B:8:0x001d), top: B:31:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int FetchFont(byte[] r12) throws java.io.IOException {
        /*
            r11 = this;
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r12)
            X.19xS r9 = new X.19xS
            r9.<init>(r0)
            r10 = 0
            int r3 = r9.readInt()     // Catch: java.io.IOException -> L83
            int r2 = r9.readInt()     // Catch: java.io.IOException -> L83
            if (r3 < 0) goto L1d
            com.ttreader.tttext.dyreader.TTTextDefinition$FontWeight[] r1 = com.ttreader.tttext.dyreader.TTTextDefinition.LIZ     // Catch: java.io.IOException -> L83
            int r0 = r1.length     // Catch: java.io.IOException -> L83
            if (r3 >= r0) goto L1d
            r8 = r1[r3]     // Catch: java.io.IOException -> L83
            goto L1f
        L1d:
            com.ttreader.tttext.dyreader.TTTextDefinition$FontWeight r8 = com.ttreader.tttext.dyreader.TTTextDefinition.FontWeight.kNormal_400     // Catch: java.io.IOException -> L83
        L1f:
            if (r2 < 0) goto L29
            com.ttreader.tttext.dyreader.TTTextDefinition$FontStyle[] r1 = com.ttreader.tttext.dyreader.TTTextDefinition.LIZIZ     // Catch: java.io.IOException -> L83
            int r0 = r1.length     // Catch: java.io.IOException -> L83
            if (r2 >= r0) goto L29
            r7 = r1[r2]     // Catch: java.io.IOException -> L83
            goto L2b
        L29:
            com.ttreader.tttext.dyreader.TTTextDefinition$FontStyle r7 = com.ttreader.tttext.dyreader.TTTextDefinition.FontStyle.kNormal     // Catch: java.io.IOException -> L83
        L2b:
            int r6 = r9.readInt()     // Catch: java.io.IOException -> L83
            X.1Bt9[] r5 = new X.C2223241Bt9[r6]     // Catch: java.io.IOException -> L83
            r4 = 0
        L32:
            if (r4 >= r6) goto L5b
            X.1Bt9 r0 = new X.1Bt9     // Catch: java.io.IOException -> L83
            r0.<init>()     // Catch: java.io.IOException -> L83
            r5[r4] = r0     // Catch: java.io.IOException -> L83
            r9.LIZ()     // Catch: java.io.IOException -> L83
            int r3 = r9.readInt()     // Catch: java.io.IOException -> L83
            r1 = r5[r4]     // Catch: java.io.IOException -> L83
            java.lang.String[] r0 = new java.lang.String[r3]     // Catch: java.io.IOException -> L83
            r1.LIZ = r0     // Catch: java.io.IOException -> L83
            r2 = 0
        L49:
            if (r2 >= r3) goto L58
            r0 = r5[r4]     // Catch: java.io.IOException -> L83
            java.lang.String[] r1 = r0.LIZ     // Catch: java.io.IOException -> L83
            java.lang.String r0 = r9.LIZ()     // Catch: java.io.IOException -> L83
            r1[r2] = r0     // Catch: java.io.IOException -> L83
            int r2 = r2 + 1
            goto L49
        L58:
            int r4 = r4 + 1
            goto L32
        L5b:
            com.ttreader.tthtmlparser.dyreader.IResourceCallback r0 = r11.callback_     // Catch: java.io.IOException -> L83
            X.1Bt5 r1 = r0.FetchFont(r5, r8, r7)     // Catch: java.io.IOException -> L83
            if (r1 != 0) goto L7a
            X.1Bt5 r1 = new X.1Bt5     // Catch: java.io.IOException -> L83
            r1.<init>()     // Catch: java.io.IOException -> L83
            android.graphics.Typeface r0 = r11.fallback_font     // Catch: java.io.IOException -> L83
            r1.LIZ = r0     // Catch: java.io.IOException -> L83
        L6c:
            X.1BsY r0 = r11.resource_manager_     // Catch: java.io.IOException -> L83
            r0.getClass()     // Catch: java.io.IOException -> L83
            com.ttreader.tttext.dyreader.JavaFontManager r0 = com.ttreader.tttext.dyreader.JavaFontManager.GetInstance()     // Catch: java.io.IOException -> L83
            int r0 = r0.RegisterFont(r1)     // Catch: java.io.IOException -> L83
            return r0
        L7a:
            android.graphics.Typeface r0 = r1.LIZ     // Catch: java.io.IOException -> L83
            if (r0 != 0) goto L6c
            android.graphics.Typeface r0 = r11.fallback_font     // Catch: java.io.IOException -> L83
            r1.LIZ = r0     // Catch: java.io.IOException -> L83
            goto L6c
        L83:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttreader.tthtmlparser.dyreader.JavaResourceCallback.FetchFont(byte[]):int");
    }

    private void WriteRunDelegate(InterfaceC2223161Bt1 interfaceC2223161Bt1, DataOutputStream dataOutputStream) throws IOException {
        if (interfaceC2223161Bt1 == null) {
            dataOutputStream.writeInt(0);
            dataOutputStream.writeFloat(0.0f);
            dataOutputStream.writeFloat(0.0f);
            dataOutputStream.writeFloat(0.0f);
            return;
        }
        dataOutputStream.writeInt(this.resource_manager_.LIZJ(interfaceC2223161Bt1));
        dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(interfaceC2223161Bt1.GetAscent()));
        interfaceC2223161Bt1.GetDescent();
        dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(0.0f));
        dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(interfaceC2223161Bt1.GetAdvance()));
    }

    private C2223231Bt8 FetchSize(String str, String str2, TTEpubDefinition.ResourceAttributes resourceAttributes) {
        return this.callback_.FetchImgSize(str, str2, resourceAttributes);
    }
}
