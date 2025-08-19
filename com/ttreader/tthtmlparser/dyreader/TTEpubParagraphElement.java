package com.ttreader.tthtmlparser.dyreader;

import X.C21749519xS;
import X.C2222871BsY;
import X.InterfaceC2223161Bt1;
import com.GlobalProxyLancet;
import com.ttreader.tthtmlparser.dyreader.TTEpubDefinition;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public class TTEpubParagraphElement {
    public final ByteArrayOutputStream array_output_stream_;
    public String class_;
    public String id_;
    public boolean is_last_;
    public final C2222871BsY manager_;
    public final DataOutputStream output_stream_;
    public String tag_;
    public TTEpubDefinition.TomatoTextType tomato_text_type_ = TTEpubDefinition.TomatoTextType.kUndefined;
    public List<String> media_idx_ = Collections.emptyList();
    public int p_idx_ = -1;
    public final ArrayList<ElementRange> elements_ = new ArrayList<>();
    public Map<String, String> extraAttributes = null;

    public static class ElementRange {
        public int e_idx;
        public int e_length;
        public int e_order;
        public int e_start_position;
    }

    public String GetClass() {
        return this.class_;
    }

    public ArrayList<ElementRange> GetElements() {
        return this.elements_;
    }

    public String GetId() {
        return this.id_;
    }

    public List<String> GetMediaIdx() {
        return this.media_idx_;
    }

    public int GetPIdx() {
        return this.p_idx_;
    }

    public String GetTag() {
        return this.tag_;
    }

    public TTEpubDefinition.TomatoTextType GetTextType() {
        return this.tomato_text_type_;
    }

    public boolean IsLast() {
        return this.is_last_;
    }

    public Map<String, String> getExtraAttributes() {
        return this.extraAttributes;
    }

    public void reset() {
        this.array_output_stream_.reset();
    }

    public byte[] toByteArray() {
        return this.array_output_stream_.toByteArray();
    }

    public void RemoveAllExtraAttachment() throws IOException {
        try {
            this.output_stream_.writeInt(5);
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void RemoveExtraAttachment(InterfaceC2223161Bt1 interfaceC2223161Bt1) throws IOException {
        try {
            this.output_stream_.writeInt(4);
            this.output_stream_.writeInt(this.manager_.LIZJ(interfaceC2223161Bt1));
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public TTEpubParagraphElement(C2222871BsY c2222871BsY) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.array_output_stream_ = byteArrayOutputStream;
        this.output_stream_ = new DataOutputStream(byteArrayOutputStream);
        this.manager_ = c2222871BsY;
    }

    public void ReadFromStream(C21749519xS c21749519xS) throws IOException {
        try {
            this.tag_ = c21749519xS.LIZ();
            this.class_ = c21749519xS.LIZ();
            this.id_ = c21749519xS.LIZ();
            int i = c21749519xS.readInt();
            int i2 = 0;
            if (i > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.ensureCapacity(i);
                int i3 = 0;
                do {
                    arrayList.add(c21749519xS.LIZ());
                    i3++;
                } while (i3 < i);
                this.media_idx_ = arrayList;
            } else {
                this.media_idx_ = Collections.emptyList();
            }
            boolean z = true;
            if (c21749519xS.readInt() != 0) {
                this.p_idx_ = c21749519xS.readInt();
                int i4 = c21749519xS.readInt();
                this.elements_.clear();
                this.elements_.ensureCapacity(i4);
                for (int i5 = 0; i5 < i4; i5++) {
                    ElementRange elementRange = new ElementRange();
                    elementRange.e_idx = c21749519xS.readInt();
                    elementRange.e_order = c21749519xS.readInt();
                    elementRange.e_length = c21749519xS.readInt();
                    elementRange.e_start_position = c21749519xS.readInt();
                    if (elementRange.e_length > 0) {
                        this.elements_.add(elementRange);
                    }
                }
            } else {
                this.p_idx_ = -1;
                this.elements_.clear();
            }
            if (c21749519xS.readInt() == 0) {
                z = false;
            }
            this.is_last_ = z;
            this.tomato_text_type_ = TTEpubDefinition.GetTomatoTextType(c21749519xS.readInt());
            int iLIZJ = c21749519xS.LIZJ();
            if (iLIZJ > 0) {
                Map<String, String> map = this.extraAttributes;
                if (map == null) {
                    this.extraAttributes = new HashMap();
                } else {
                    map.clear();
                }
                do {
                    this.extraAttributes.put(c21749519xS.LIZ(), c21749519xS.LIZ());
                    i2++;
                } while (i2 < iLIZJ);
            }
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw e;
        }
    }

    public void InsertExtraAttachmentBegin(InterfaceC2223161Bt1 interfaceC2223161Bt1, boolean z) throws IOException {
        try {
            this.output_stream_.writeInt(3);
            if (!z) {
                this.output_stream_.writeInt(0);
            } else {
                this.output_stream_.writeInt(1);
            }
            this.output_stream_.writeInt(this.manager_.LIZJ(interfaceC2223161Bt1));
            this.output_stream_.writeFloat(TTEpubUtils.Px2Dp(interfaceC2223161Bt1.GetAscent()));
            DataOutputStream dataOutputStream = this.output_stream_;
            interfaceC2223161Bt1.GetDescent();
            dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(0.0f));
            this.output_stream_.writeFloat(TTEpubUtils.Px2Dp(interfaceC2223161Bt1.GetAdvance()));
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void InsertExtraAttachmentEnd(InterfaceC2223161Bt1 interfaceC2223161Bt1, boolean z) throws IOException {
        try {
            this.output_stream_.writeInt(2);
            if (!z) {
                this.output_stream_.writeInt(0);
            } else {
                this.output_stream_.writeInt(1);
            }
            this.output_stream_.writeInt(this.manager_.LIZJ(interfaceC2223161Bt1));
            this.output_stream_.writeFloat(TTEpubUtils.Px2Dp(interfaceC2223161Bt1.GetAscent()));
            DataOutputStream dataOutputStream = this.output_stream_;
            interfaceC2223161Bt1.GetDescent();
            dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(0.0f));
            this.output_stream_.writeFloat(TTEpubUtils.Px2Dp(interfaceC2223161Bt1.GetAdvance()));
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
