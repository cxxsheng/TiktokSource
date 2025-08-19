package com.ss.android.ugc.aweme.tools.infini.core.config;

import X.C1881850yxg;
import X.C1921000zyp;
import X.C1G59;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
import X.InterfaceC729710Sd4;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.AiEnhanceTemplate;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAddImage;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoCaption;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBeauty;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorBrush;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorCustomSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEffect;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorFilter;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorFlashMobSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorHDR;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorHashTagSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorImageAdjust;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorInfoSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorLyricSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMentionSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorMusic;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorNewHashtagSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorPinch;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorPlayControl;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorPoiSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorProgressBar;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorQuickSave;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSettings;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorShare;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTag;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTextSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorThumbs;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorUnifyTrimCrop;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorVoiceChange;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorVoteSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEraseSourceInfoTemplate;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureGenericTemplate;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes33.dex */
public final class InfiniOpenConfigComponent extends LogicComponent<InterfaceC729650Scy> implements InterfaceC729650Scy, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy C1;
    public final Lazy C2;
    public final Lazy C3;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy G2;
    public final Lazy G3;
    public final Lazy H;
    public final Lazy H0;
    public final Lazy H1;
    public final Lazy H2;
    public final Lazy H3;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f13215J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy L0;
    public final Lazy L1;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13216O;
    public final Lazy P;
    public final Lazy P0;
    public final Lazy P1;
    public final Lazy P2;
    public final Lazy P3;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy T1;
    public final Lazy T2;
    public final Lazy U;
    public final Lazy V;
    public final Lazy V0;
    public final Lazy V1;
    public final Lazy V2;
    public final Lazy V3;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13217X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13218Y;
    public final Lazy Z;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy b1;
    public final Lazy b2;
    public final Lazy b4;
    public boolean c;
    public final List<FunctionName> d;
    public final String e;
    public final CreationData f;
    public final Lazy g;
    public final Lazy g1;
    public final boolean g2;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy k4;
    public final Lazy l;
    public final Lazy l4;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13219m;
    public final Lazy m4;
    public final Lazy n;
    public final Lazy n4;
    public final Lazy o;
    public final Lazy o3;
    public final Lazy o4;
    public final Lazy p;
    public final Lazy p1;
    public final Lazy p2;
    public final Lazy p4;
    public final Lazy q;
    public final Lazy q4;
    public final Lazy r;
    public final Lazy r4;
    public final Lazy s;
    public final Lazy s4;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13220t;
    public final Lazy u;
    public final Lazy u1;
    public final Lazy u2;
    public final Lazy v;
    public final Lazy v1;
    public final Lazy v2;
    public final Lazy w;
    public final Lazy x;
    public final Lazy x1;
    public final Lazy x2;
    public final Lazy y;
    public final Lazy y1;
    public final Lazy y2;
    public final Lazy z;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getImageTemplate() {
        return this.g2;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FunctionName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FunctionName[] $VALUES;
        public static final FunctionName AIImageExpand;
        public static final FunctionName AddImage;
        public static final FunctionName Adjustment;
        public static final FunctionName AiEnhance;
        public static final FunctionName AutoCaption;
        public static final FunctionName Beauty;
        public static final FunctionName Brush;
        public static final FunctionName CustomSticker;
        public static final FunctionName Effect;
        public static final FunctionName EraseSourceInfo;
        public static final FunctionName Filter;
        public static final FunctionName FlashMob;
        public static final FunctionName GenericTemplate;
        public static final FunctionName HashtagSticker;
        public static final FunctionName Hdr;
        public static final FunctionName ImageAdjust;
        public static final FunctionName InfoSticker;
        public static final FunctionName LyricSticker;
        public static final FunctionName MentionSticker;
        public static final FunctionName Music;
        public static final FunctionName NewHashtagSticker;
        public static final FunctionName Pinch;
        public static final FunctionName PlayControl;
        public static final FunctionName PoiSticker;
        public static final FunctionName Privacy;
        public static final FunctionName ProgressBar;
        public static final FunctionName QuickSave;
        public static final FunctionName Settings;
        public static final FunctionName Share;
        public static final FunctionName Sticker;
        public static final FunctionName Tag;
        public static final FunctionName TextSticker;
        public static final FunctionName Thumbs;
        public static final FunctionName UnifyTrimCrop;
        public static final FunctionName VoiceChange;
        public static final FunctionName VoteSticker;

        public static EnumEntries<FunctionName> getEntries() {
            return $ENTRIES;
        }

        public static FunctionName[] values() {
            return (FunctionName[]) $VALUES.clone();
        }

        static {
            FunctionName functionName = new FunctionName("Music", 0);
            Music = functionName;
            FunctionName functionName2 = new FunctionName("VoiceChange", 1);
            VoiceChange = functionName2;
            FunctionName functionName3 = new FunctionName("Settings", 2);
            Settings = functionName3;
            FunctionName functionName4 = new FunctionName("Share", 3);
            Share = functionName4;
            FunctionName functionName5 = new FunctionName("QuickSave", 4);
            QuickSave = functionName5;
            FunctionName functionName6 = new FunctionName("Pinch", 5);
            Pinch = functionName6;
            FunctionName functionName7 = new FunctionName("Thumbs", 6);
            Thumbs = functionName7;
            FunctionName functionName8 = new FunctionName("ProgressBar", 7);
            ProgressBar = functionName8;
            FunctionName functionName9 = new FunctionName("Effect", 8);
            Effect = functionName9;
            FunctionName functionName10 = new FunctionName("AutoCaption", 9);
            AutoCaption = functionName10;
            FunctionName functionName11 = new FunctionName("Tag", 10);
            Tag = functionName11;
            FunctionName functionName12 = new FunctionName("Sticker", 11);
            Sticker = functionName12;
            FunctionName functionName13 = new FunctionName("InfoSticker", 12);
            InfoSticker = functionName13;
            FunctionName functionName14 = new FunctionName("CustomSticker", 13);
            CustomSticker = functionName14;
            FunctionName functionName15 = new FunctionName("TextSticker", 14);
            TextSticker = functionName15;
            FunctionName functionName16 = new FunctionName("HashtagSticker", 15);
            HashtagSticker = functionName16;
            FunctionName functionName17 = new FunctionName("MentionSticker", 16);
            MentionSticker = functionName17;
            FunctionName functionName18 = new FunctionName("FlashMob", 17);
            FlashMob = functionName18;
            FunctionName functionName19 = new FunctionName("NewHashtagSticker", 18);
            NewHashtagSticker = functionName19;
            FunctionName functionName20 = new FunctionName("LyricSticker", 19);
            LyricSticker = functionName20;
            FunctionName functionName21 = new FunctionName("PoiSticker", 20);
            PoiSticker = functionName21;
            FunctionName functionName22 = new FunctionName("VoteSticker", 21);
            VoteSticker = functionName22;
            FunctionName functionName23 = new FunctionName("Hdr", 22);
            Hdr = functionName23;
            FunctionName functionName24 = new FunctionName("Filter", 23);
            Filter = functionName24;
            FunctionName functionName25 = new FunctionName("Adjustment", 24);
            Adjustment = functionName25;
            FunctionName functionName26 = new FunctionName("Beauty", 25);
            Beauty = functionName26;
            FunctionName functionName27 = new FunctionName("ImageAdjust", 26);
            ImageAdjust = functionName27;
            FunctionName functionName28 = new FunctionName("AddImage", 27);
            AddImage = functionName28;
            FunctionName functionName29 = new FunctionName("UnifyTrimCrop", 28);
            UnifyTrimCrop = functionName29;
            FunctionName functionName30 = new FunctionName("Brush", 29);
            Brush = functionName30;
            FunctionName functionName31 = new FunctionName("AIImageExpand", 30);
            AIImageExpand = functionName31;
            FunctionName functionName32 = new FunctionName("GenericTemplate", 31);
            GenericTemplate = functionName32;
            FunctionName functionName33 = new FunctionName("EraseSourceInfo", 32);
            EraseSourceInfo = functionName33;
            FunctionName functionName34 = new FunctionName("AiEnhance", 33);
            AiEnhance = functionName34;
            FunctionName functionName35 = new FunctionName("Privacy", 34);
            Privacy = functionName35;
            FunctionName functionName36 = new FunctionName("PlayControl", 35);
            PlayControl = functionName36;
            FunctionName[] functionNameArr = {functionName, functionName2, functionName3, functionName4, functionName5, functionName6, functionName7, functionName8, functionName9, functionName10, functionName11, functionName12, functionName13, functionName14, functionName15, functionName16, functionName17, functionName18, functionName19, functionName20, functionName21, functionName22, functionName23, functionName24, functionName25, functionName26, functionName27, functionName28, functionName29, functionName30, functionName31, functionName32, functionName33, functionName34, functionName35, functionName36};
            $VALUES = functionNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(functionNameArr);
        }

        public static FunctionName valueOf(String str) {
            return (FunctionName) Enum.valueOf(FunctionName.class, str);
        }

        public FunctionName(String str, int i) {
        }
    }

    @Override // X.InterfaceC729650Scy
    public final boolean AH() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Bq() {
        return ((Boolean) this.f13220t.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean CJ() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean DC0() {
        return ((Boolean) this.S.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Da1() {
        return ((Boolean) this.n4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Dh0() {
        return ((Boolean) this.R.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Dh1() {
        return ((Boolean) this.M.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Ih0() {
        return ((Boolean) this.N.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Iv0() {
        return ((Boolean) this.k4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean JR0() {
        return ((Boolean) this.o.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean KW() {
        return ((Boolean) this.f13217X.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean LJ0() {
        return ((Boolean) this.g1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Le0() {
        return ((Boolean) this.T1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean M0() {
        return ((Boolean) this.H0.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean N70() {
        return ((Boolean) this.f13218Y.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean N80() {
        return ((Boolean) this.p4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean PJ() {
        return ((Boolean) this.V0.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Qu() {
        return ((Boolean) this.y.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean RU() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean Rr() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean UI0() {
        return ((Boolean) this.V.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean UW0() {
        return ((Boolean) this.x.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean VY() {
        return ((Boolean) this.z.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean W6() {
        return ((Boolean) this.u1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean WD() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean aK0() {
        return ((Boolean) this.V1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final Integer bq() {
        return (Integer) this.w.getValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean dq() {
        return ((Boolean) this.Z.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean eH() {
        return ((Boolean) this.l4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean ed() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean el() {
        return ((Boolean) this.v2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getAutoPlay() {
        return ((Boolean) this.P1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getBackground() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getBrush() {
        return ((Boolean) this.H.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getFilter() {
        return ((Boolean) this.p1.getValue()).booleanValue();
    }

    public final boolean getMusic() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getPrivacy() {
        return ((Boolean) this.B.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getSettings() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getSticker() {
        return ((Boolean) this.P.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getStickerText() {
        return ((Boolean) this.T.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean getTag() {
        return ((Boolean) this.f13216O.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean hi0() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean hm0() {
        return ((Boolean) this.T2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean ip0() {
        return ((Boolean) this.W.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean mD0() {
        return ((Boolean) this.y1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean mq0() {
        return ((Boolean) this.L1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean n30() {
        return ((Boolean) this.I.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean n80() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean nA0() {
        return ((Boolean) this.m4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean oj() {
        return ((Boolean) this.U.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean qO0() {
        return ((Boolean) this.G.getValue()).booleanValue();
    }

    public final PageEditor s0() {
        FeatureConfig featureConfig = this.f.getFeatureConfig();
        if (featureConfig != null) {
            return featureConfig.getPageEditor();
        }
        return null;
    }

    public final boolean t0() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean t40() {
        return ((Boolean) this.L0.getValue()).booleanValue();
    }

    public final boolean u0() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean uk0() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean vc1() {
        return ((Boolean) this.P0.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean wE() {
        return ((Boolean) this.H1.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final InterfaceC729710Sd4 wn0() {
        return (InterfaceC729710Sd4) this.q4.getValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean yb1() {
        return ((Boolean) this.u2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean yi0() {
        return ((Boolean) this.o4.getValue()).booleanValue();
    }

    @Override // X.InterfaceC729650Scy
    public final boolean zi() {
        return ((Boolean) this.Q.getValue()).booleanValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        ComponentLoadMode componentLoadMode;
        EnableMode enable;
        EnableMode enable2;
        EnableMode enable3;
        EnableMode enable4;
        EnableMode enable5;
        EnableMode enable6;
        EnableMode enable7;
        EnableMode enable8;
        EnableMode enable9;
        EnableMode enable10;
        EnableMode enable11;
        EnableMode enable12;
        EnableMode enable13;
        EnableMode enable14;
        EnableMode enable15;
        EnableMode enable16;
        EnableMode enableMode;
        EnableMode enable17;
        EnableMode enable18;
        EnableMode enable19;
        EnableMode enable20;
        EnableMode enable21;
        EnableMode enable22;
        EnableMode enable23;
        EnableMode enable24;
        EnableMode enable25;
        EnableMode enable26;
        EnableMode enable27;
        EnableMode enable28;
        EnableMode enable29;
        EnableMode enable30;
        EnableMode enable31;
        FeatureEditor feature;
        FeatureEditorPlayControl playControl;
        FeatureEditor feature2;
        FeatureEditorBrush brush;
        FeatureEditor feature3;
        AiEnhanceTemplate aiEnhance;
        FeatureEditor feature4;
        FeatureEraseSourceInfoTemplate eraseSourceInfo;
        FeatureEditor feature5;
        FeatureGenericTemplate genericTemplate;
        FeatureEditor feature6;
        FeatureEditorUnifyTrimCrop unifyTrimCrop;
        FeatureEditor feature7;
        FeatureEditorAddImage addImage;
        FeatureEditor feature8;
        FeatureEditorImageAdjust imageAdjust;
        FeatureEditor feature9;
        FeatureEditorBeauty beauty;
        FeatureEditor feature10;
        FeatureEditorFilter filter;
        FeatureEditor feature11;
        FeatureEditorHDR hdr;
        FeatureEditor feature12;
        FeatureEditorSticker sticker;
        FeatureEditorVoteSticker voteSticker;
        FeatureEditor feature13;
        FeatureEditorSticker sticker2;
        FeatureEditorPoiSticker poiSticker;
        FeatureEditor feature14;
        FeatureEditorSticker sticker3;
        FeatureEditorLyricSticker lyricSticker;
        FeatureEditor feature15;
        FeatureEditorSticker sticker4;
        FeatureEditorNewHashtagSticker newHashtagSticker;
        FeatureEditor feature16;
        FeatureEditorSticker sticker5;
        FeatureEditorFlashMobSticker flashMob;
        FeatureEditor feature17;
        FeatureEditorSticker sticker6;
        FeatureEditorMentionSticker mentionSticker;
        Boolean enable32;
        FeatureEditor feature18;
        FeatureEditorSticker sticker7;
        FeatureEditorHashTagSticker hashtagSticker;
        FeatureEditor feature19;
        FeatureEditorSticker sticker8;
        FeatureEditorTextSticker textSticker;
        FeatureEditor feature20;
        FeatureEditorSticker sticker9;
        FeatureEditorCustomSticker customSticker;
        FeatureEditor feature21;
        FeatureEditorSticker sticker10;
        FeatureEditorInfoSticker infoSticker;
        FeatureEditor feature22;
        FeatureEditorSticker sticker11;
        FeatureEditor feature23;
        FeatureEditorTag tag;
        FeatureEditor feature24;
        FeatureEditorAutoCaption autoCaption;
        FeatureEditor feature25;
        FeatureEditorEffect effect;
        FeatureEditor feature26;
        FeatureEditorProgressBar progressBar;
        FeatureEditor feature27;
        FeatureEditorThumbs thumbs;
        FeatureEditor feature28;
        FeatureEditorPinch pinch;
        FeatureEditor feature29;
        FeatureEditorQuickSave quickSave;
        FeatureEditor feature30;
        FeatureEditorShare share;
        FeatureEditor feature31;
        FeatureEditorSettings settings;
        FeatureEditor feature32;
        FeatureEditorVoiceChange voiceChange;
        FeatureEditor feature33;
        FeatureEditorMusic music;
        super.onCreate();
        PageEditor pageEditorS0 = s0();
        EnableMode enable33 = null;
        if (pageEditorS0 != null) {
            componentLoadMode = pageEditorS0.getComponentLoadMode();
        } else {
            componentLoadMode = null;
        }
        if (componentLoadMode == ComponentLoadMode.INCREASE) {
            C1921000zyp[] c1921000zypArr = new C1921000zyp[33];
            PageEditor pageEditorS02 = s0();
            if (pageEditorS02 != null && (feature33 = pageEditorS02.getFeature()) != null && (music = feature33.getMusic()) != null) {
                enable = music.getEnable();
            } else {
                enable = null;
            }
            c1921000zypArr[0] = new C1921000zyp(enable, FunctionName.Music);
            PageEditor pageEditorS03 = s0();
            if (pageEditorS03 != null && (feature32 = pageEditorS03.getFeature()) != null && (voiceChange = feature32.getVoiceChange()) != null) {
                enable2 = voiceChange.getEnable();
            } else {
                enable2 = null;
            }
            c1921000zypArr[1] = new C1921000zyp(enable2, FunctionName.VoiceChange);
            PageEditor pageEditorS04 = s0();
            if (pageEditorS04 != null && (feature31 = pageEditorS04.getFeature()) != null && (settings = feature31.getSettings()) != null) {
                enable3 = settings.getEnable();
            } else {
                enable3 = null;
            }
            c1921000zypArr[2] = new C1921000zyp(enable3, FunctionName.Settings);
            PageEditor pageEditorS05 = s0();
            if (pageEditorS05 != null && (feature30 = pageEditorS05.getFeature()) != null && (share = feature30.getShare()) != null) {
                enable4 = share.getEnable();
            } else {
                enable4 = null;
            }
            c1921000zypArr[3] = new C1921000zyp(enable4, FunctionName.Share);
            PageEditor pageEditorS06 = s0();
            if (pageEditorS06 != null && (feature29 = pageEditorS06.getFeature()) != null && (quickSave = feature29.getQuickSave()) != null) {
                enable5 = quickSave.getEnable();
            } else {
                enable5 = null;
            }
            c1921000zypArr[4] = new C1921000zyp(enable5, FunctionName.QuickSave);
            PageEditor pageEditorS07 = s0();
            if (pageEditorS07 != null && (feature28 = pageEditorS07.getFeature()) != null && (pinch = feature28.getPinch()) != null) {
                enable6 = pinch.getEnable();
            } else {
                enable6 = null;
            }
            c1921000zypArr[5] = new C1921000zyp(enable6, FunctionName.Pinch);
            PageEditor pageEditorS08 = s0();
            if (pageEditorS08 != null && (feature27 = pageEditorS08.getFeature()) != null && (thumbs = feature27.getThumbs()) != null) {
                enable7 = thumbs.getEnable();
            } else {
                enable7 = null;
            }
            c1921000zypArr[6] = new C1921000zyp(enable7, FunctionName.Thumbs);
            PageEditor pageEditorS09 = s0();
            if (pageEditorS09 != null && (feature26 = pageEditorS09.getFeature()) != null && (progressBar = feature26.getProgressBar()) != null) {
                enable8 = progressBar.getEnable();
            } else {
                enable8 = null;
            }
            c1921000zypArr[7] = new C1921000zyp(enable8, FunctionName.ProgressBar);
            PageEditor pageEditorS010 = s0();
            if (pageEditorS010 != null && (feature25 = pageEditorS010.getFeature()) != null && (effect = feature25.getEffect()) != null) {
                enable9 = effect.getEnable();
            } else {
                enable9 = null;
            }
            c1921000zypArr[8] = new C1921000zyp(enable9, FunctionName.Effect);
            PageEditor pageEditorS011 = s0();
            if (pageEditorS011 != null && (feature24 = pageEditorS011.getFeature()) != null && (autoCaption = feature24.getAutoCaption()) != null) {
                enable10 = autoCaption.getEnable();
            } else {
                enable10 = null;
            }
            c1921000zypArr[9] = new C1921000zyp(enable10, FunctionName.AutoCaption);
            PageEditor pageEditorS012 = s0();
            if (pageEditorS012 != null && (feature23 = pageEditorS012.getFeature()) != null && (tag = feature23.getTag()) != null) {
                enable11 = tag.getEnable();
            } else {
                enable11 = null;
            }
            c1921000zypArr[10] = new C1921000zyp(enable11, FunctionName.Tag);
            PageEditor pageEditorS013 = s0();
            if (pageEditorS013 != null && (feature22 = pageEditorS013.getFeature()) != null && (sticker11 = feature22.getSticker()) != null) {
                enable12 = sticker11.getEnable();
            } else {
                enable12 = null;
            }
            c1921000zypArr[11] = new C1921000zyp(enable12, FunctionName.Sticker);
            PageEditor pageEditorS014 = s0();
            if (pageEditorS014 != null && (feature21 = pageEditorS014.getFeature()) != null && (sticker10 = feature21.getSticker()) != null && (infoSticker = sticker10.getInfoSticker()) != null) {
                enable13 = infoSticker.getEnable();
            } else {
                enable13 = null;
            }
            c1921000zypArr[12] = new C1921000zyp(enable13, FunctionName.InfoSticker);
            PageEditor pageEditorS015 = s0();
            if (pageEditorS015 != null && (feature20 = pageEditorS015.getFeature()) != null && (sticker9 = feature20.getSticker()) != null && (customSticker = sticker9.getCustomSticker()) != null) {
                enable14 = customSticker.getEnable();
            } else {
                enable14 = null;
            }
            c1921000zypArr[13] = new C1921000zyp(enable14, FunctionName.CustomSticker);
            PageEditor pageEditorS016 = s0();
            if (pageEditorS016 != null && (feature19 = pageEditorS016.getFeature()) != null && (sticker8 = feature19.getSticker()) != null && (textSticker = sticker8.getTextSticker()) != null) {
                enable15 = textSticker.getEnable();
            } else {
                enable15 = null;
            }
            c1921000zypArr[14] = new C1921000zyp(enable15, FunctionName.TextSticker);
            PageEditor pageEditorS017 = s0();
            if (pageEditorS017 != null && (feature18 = pageEditorS017.getFeature()) != null && (sticker7 = feature18.getSticker()) != null && (hashtagSticker = sticker7.getHashtagSticker()) != null) {
                enable16 = hashtagSticker.getEnable();
            } else {
                enable16 = null;
            }
            c1921000zypArr[15] = new C1921000zyp(enable16, FunctionName.HashtagSticker);
            PageEditor pageEditorS018 = s0();
            if (pageEditorS018 != null && (feature17 = pageEditorS018.getFeature()) != null && (sticker6 = feature17.getSticker()) != null && (mentionSticker = sticker6.getMentionSticker()) != null && (enable32 = mentionSticker.getEnable()) != null) {
                if (enable32.booleanValue()) {
                    enableMode = EnableMode.ENABLEMOEE_WITH_STATUS;
                } else {
                    enableMode = EnableMode.ENABLEMOEE_FORCE_CLOSE;
                }
            } else {
                enableMode = null;
            }
            c1921000zypArr[16] = new C1921000zyp(enableMode, FunctionName.MentionSticker);
            PageEditor pageEditorS019 = s0();
            if (pageEditorS019 != null && (feature16 = pageEditorS019.getFeature()) != null && (sticker5 = feature16.getSticker()) != null && (flashMob = sticker5.getFlashMob()) != null) {
                enable17 = flashMob.getEnable();
            } else {
                enable17 = null;
            }
            c1921000zypArr[17] = new C1921000zyp(enable17, FunctionName.FlashMob);
            PageEditor pageEditorS020 = s0();
            if (pageEditorS020 != null && (feature15 = pageEditorS020.getFeature()) != null && (sticker4 = feature15.getSticker()) != null && (newHashtagSticker = sticker4.getNewHashtagSticker()) != null) {
                enable18 = newHashtagSticker.getEnable();
            } else {
                enable18 = null;
            }
            c1921000zypArr[18] = new C1921000zyp(enable18, FunctionName.NewHashtagSticker);
            PageEditor pageEditorS021 = s0();
            if (pageEditorS021 != null && (feature14 = pageEditorS021.getFeature()) != null && (sticker3 = feature14.getSticker()) != null && (lyricSticker = sticker3.getLyricSticker()) != null) {
                enable19 = lyricSticker.getEnable();
            } else {
                enable19 = null;
            }
            c1921000zypArr[19] = new C1921000zyp(enable19, FunctionName.LyricSticker);
            PageEditor pageEditorS022 = s0();
            if (pageEditorS022 != null && (feature13 = pageEditorS022.getFeature()) != null && (sticker2 = feature13.getSticker()) != null && (poiSticker = sticker2.getPoiSticker()) != null) {
                enable20 = poiSticker.getEnable();
            } else {
                enable20 = null;
            }
            c1921000zypArr[20] = new C1921000zyp(enable20, FunctionName.PoiSticker);
            PageEditor pageEditorS023 = s0();
            if (pageEditorS023 != null && (feature12 = pageEditorS023.getFeature()) != null && (sticker = feature12.getSticker()) != null && (voteSticker = sticker.getVoteSticker()) != null) {
                enable21 = voteSticker.getEnable();
            } else {
                enable21 = null;
            }
            c1921000zypArr[21] = new C1921000zyp(enable21, FunctionName.VoteSticker);
            PageEditor pageEditorS024 = s0();
            if (pageEditorS024 != null && (feature11 = pageEditorS024.getFeature()) != null && (hdr = feature11.getHdr()) != null) {
                enable22 = hdr.getEnable();
            } else {
                enable22 = null;
            }
            c1921000zypArr[22] = new C1921000zyp(enable22, FunctionName.Hdr);
            PageEditor pageEditorS025 = s0();
            if (pageEditorS025 != null && (feature10 = pageEditorS025.getFeature()) != null && (filter = feature10.getFilter()) != null) {
                enable23 = filter.getEnable();
            } else {
                enable23 = null;
            }
            c1921000zypArr[23] = new C1921000zyp(enable23, FunctionName.Filter);
            PageEditor pageEditorS026 = s0();
            if (pageEditorS026 != null && (feature9 = pageEditorS026.getFeature()) != null && (beauty = feature9.getBeauty()) != null) {
                enable24 = beauty.getEnable();
            } else {
                enable24 = null;
            }
            c1921000zypArr[24] = new C1921000zyp(enable24, FunctionName.Beauty);
            PageEditor pageEditorS027 = s0();
            if (pageEditorS027 != null && (feature8 = pageEditorS027.getFeature()) != null && (imageAdjust = feature8.getImageAdjust()) != null) {
                enable25 = imageAdjust.getEnable();
            } else {
                enable25 = null;
            }
            c1921000zypArr[25] = new C1921000zyp(enable25, FunctionName.ImageAdjust);
            PageEditor pageEditorS028 = s0();
            if (pageEditorS028 != null && (feature7 = pageEditorS028.getFeature()) != null && (addImage = feature7.getAddImage()) != null) {
                enable26 = addImage.getEnable();
            } else {
                enable26 = null;
            }
            c1921000zypArr[26] = new C1921000zyp(enable26, FunctionName.AddImage);
            PageEditor pageEditorS029 = s0();
            if (pageEditorS029 != null && (feature6 = pageEditorS029.getFeature()) != null && (unifyTrimCrop = feature6.getUnifyTrimCrop()) != null) {
                enable27 = unifyTrimCrop.getEnable();
            } else {
                enable27 = null;
            }
            c1921000zypArr[27] = new C1921000zyp(enable27, FunctionName.UnifyTrimCrop);
            PageEditor pageEditorS030 = s0();
            if (pageEditorS030 != null && (feature5 = pageEditorS030.getFeature()) != null && (genericTemplate = feature5.getGenericTemplate()) != null) {
                enable28 = genericTemplate.getEnable();
            } else {
                enable28 = null;
            }
            c1921000zypArr[28] = new C1921000zyp(enable28, FunctionName.GenericTemplate);
            PageEditor pageEditorS031 = s0();
            if (pageEditorS031 != null && (feature4 = pageEditorS031.getFeature()) != null && (eraseSourceInfo = feature4.getEraseSourceInfo()) != null) {
                enable29 = eraseSourceInfo.getEnable();
            } else {
                enable29 = null;
            }
            c1921000zypArr[29] = new C1921000zyp(enable29, FunctionName.EraseSourceInfo);
            PageEditor pageEditorS032 = s0();
            if (pageEditorS032 != null && (feature3 = pageEditorS032.getFeature()) != null && (aiEnhance = feature3.getAiEnhance()) != null) {
                enable30 = aiEnhance.getEnable();
            } else {
                enable30 = null;
            }
            c1921000zypArr[30] = new C1921000zyp(enable30, FunctionName.AiEnhance);
            PageEditor pageEditorS033 = s0();
            if (pageEditorS033 != null && (feature2 = pageEditorS033.getFeature()) != null && (brush = feature2.getBrush()) != null) {
                enable31 = brush.getEnable();
            } else {
                enable31 = null;
            }
            c1921000zypArr[31] = new C1921000zyp(enable31, FunctionName.Brush);
            PageEditor pageEditorS034 = s0();
            if (pageEditorS034 != null && (feature = pageEditorS034.getFeature()) != null && (playControl = feature.getPlayControl()) != null) {
                enable33 = playControl.getEnable();
            }
            c1921000zypArr[32] = new C1921000zyp(enable33, FunctionName.PlayControl);
            int i = 0;
            do {
                C1921000zyp c1921000zyp = c1921000zypArr[i];
                EnableMode enableMode2 = c1921000zyp.LIZ;
                if (enableMode2 != null && (enableMode2 == EnableMode.ENABLEMOEE_FORCE_OPEN || enableMode2 == EnableMode.ENABLEMOEE_WITH_STATUS)) {
                    ((ArrayList) this.d).add(c1921000zyp.LIZIZ);
                }
                i++;
            } while (i < 33);
        }
        if (this.a.LIZLLL(InfiniWindowsPreviewApi.class)) {
            whenReadyOrThrowInternal(this.a, InfiniWindowsPreviewApi.class, new ALambdaS921S0100000_37(this, 526));
        }
    }

    public final void x0(String str) {
        if (!this.c) {
            ((ArrayList) this.b.getValue()).add(str);
        } else {
            C1G59.LJIILIIL(C1881850yxg.LIZIZ, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x04e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InfiniOpenConfigComponent(com.bytedance.objectcontainer.ObjectContainer r4) {
        /*
            Method dump skipped, instructions count: 1254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.config.InfiniOpenConfigComponent.<init>(com.bytedance.objectcontainer.ObjectContainer):void");
    }
}
