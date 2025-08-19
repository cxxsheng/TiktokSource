package com.ttreader.tthtmlparser.dyreader;

import X.C2223201Bt5;
import X.C2223231Bt8;
import X.C2223241Bt9;
import X.InterfaceC2223151Bt0;
import X.InterfaceC2223161Bt1;
import X.InterfaceC2223171Bt2;
import android.graphics.Typeface;
import com.ttreader.tthtmlparser.dyreader.TTEpubDefinition;
import com.ttreader.tttext.dyreader.TTTextDefinition;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes43.dex */
public interface IResourceCallback {
    C2223201Bt5 FetchFont(C2223241Bt9[] c2223241Bt9Arr, TTTextDefinition.FontWeight fontWeight, TTTextDefinition.FontStyle fontStyle);

    InterfaceC2223171Bt2 FetchFootnoteInfo(String str, String str2);

    C2223231Bt8 FetchImgSize(String str, String str2, TTEpubDefinition.ResourceAttributes resourceAttributes);

    InterfaceC2223161Bt1 FetchInlineAd(String str, Map<String, String> map, int i, int i2);

    InterfaceC2223151Bt0 FetchLinkInfo(String str);

    byte[] FetchResourceData(String str, String str2, TTEpubDefinition.ResourceType resourceType);

    InterfaceC2223161Bt1 FetchRunDelegate(String str, String str2, TTEpubDefinition.ResourceAttributes resourceAttributes, C2223231Bt8 c2223231Bt8);

    void NotifyParagraphElement(TTEpubParagraphElement tTEpubParagraphElement);

    void OnParseStart();

    void OnParserFinished();

    void ReportParserErrorMsgs(ArrayList<TTEpubParserErrorMsg> arrayList);

    void onCallbackError(Exception exc);

    /* renamed from: com.ttreader.tthtmlparser.dyreader.IResourceCallback$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static InterfaceC2223171Bt2 $default$FetchFootnoteInfo(IResourceCallback iResourceCallback, String str, String str2) {
            return null;
        }

        public static C2223231Bt8 $default$FetchImgSize(IResourceCallback iResourceCallback, String str, String str2, TTEpubDefinition.ResourceAttributes resourceAttributes) {
            return null;
        }

        public static InterfaceC2223161Bt1 $default$FetchInlineAd(IResourceCallback iResourceCallback, String str, Map map, int i, int i2) {
            return null;
        }

        public static InterfaceC2223151Bt0 $default$FetchLinkInfo(IResourceCallback iResourceCallback, String str) {
            return null;
        }

        public static byte[] $default$FetchResourceData(IResourceCallback iResourceCallback, String str, String str2, TTEpubDefinition.ResourceType resourceType) {
            return null;
        }

        public static void $default$NotifyParagraphElement(IResourceCallback iResourceCallback, TTEpubParagraphElement tTEpubParagraphElement) {
        }

        public static void $default$OnParseStart(IResourceCallback iResourceCallback) {
        }

        public static void $default$OnParserFinished(IResourceCallback iResourceCallback) {
        }

        public static void $default$ReportParserErrorMsgs(IResourceCallback iResourceCallback, ArrayList arrayList) {
        }

        public static void $default$onCallbackError(IResourceCallback iResourceCallback, Exception exc) {
        }

        public static C2223201Bt5 $default$FetchFont(IResourceCallback iResourceCallback, C2223241Bt9[] c2223241Bt9Arr, TTTextDefinition.FontWeight fontWeight, TTTextDefinition.FontStyle fontStyle) {
            C2223201Bt5 c2223201Bt5 = new C2223201Bt5();
            c2223201Bt5.LIZ = Typeface.DEFAULT;
            return c2223201Bt5;
        }
    }
}
