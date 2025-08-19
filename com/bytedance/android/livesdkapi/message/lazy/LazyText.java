package com.bytedance.android.livesdkapi.message.lazy;

import X.C07WH;
import X.C21247617yh;
import X.C21247717yi;
import X.C21248617yr;
import X.InterfaceC21248117ym;
import Y.AObjectS488S0100000_5;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(LazyTextJsonAdapter.class)
/* loaded from: classes51.dex */
public final class LazyText extends FlexModelBase<ITextWrapper> implements ITextWrapper, C07WH {
    public static final Companion Companion = new Companion();
    public static final InterfaceC21248117ym<LazyText> META = new C21247717yi(LazyText.class, new C21247617yh("webcast.data.Text"));
    public static boolean lazySupport = true;
    public final Lazy _text$delegate;
    public IText jsonDecoded;
    public byte[] rawPB;
    public JsonObject serializedJson;

    public final IText getJsonDecoded$live_model_api_release() {
        return this.jsonDecoded;
    }

    @Override // com.bytedance.android.livesdkapi.message.lazy.ITextWrapper
    public byte[] getRawPB() {
        return this.rawPB;
    }

    public final JsonObject getSerializedJson$live_model_api_release() {
        return this.serializedJson;
    }

    public LazyText() {
        this((byte[]) null);
    }

    private final IText get_text() {
        return (IText) this._text$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.message.lazy.ITextWrapper
    public IText getText() {
        IText iText = get_text();
        if (iText == null) {
            return this.jsonDecoded;
        }
        return iText;
    }

    public static final class Companion {
        public static InterfaceC21248117ym LIZ() {
            return LazyText.META;
        }

        public final void setLazySupport(boolean z) {
            LazyText.lazySupport = z;
        }
    }

    public final void setJsonDecoded$live_model_api_release(IText iText) {
        this.jsonDecoded = iText;
    }

    @Override // com.bytedance.android.livesdkapi.message.lazy.ITextWrapper
    public void setRawPB(byte[] bArr) {
        this.rawPB = bArr;
    }

    public final void setSerializedJson$live_model_api_release(JsonObject jsonObject) {
        this.serializedJson = jsonObject;
    }

    public LazyText(byte[] bArr) {
        super(ITextWrapper.class);
        this.rawPB = bArr;
        this._text$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS488S0100000_5(this, 0));
    }

    public static final IText _text_delegate$lambda$2(LazyText lazyText) {
        byte[] rawPB = lazyText.getRawPB();
        if (rawPB == null) {
            return null;
        }
        IText iText = (IText) C21248617yr.LIZJ(rawPB, IText.class);
        lazyText.setRawPB(null);
        return iText;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LazyText(ProtoReader reader) {
        this(reader.readByteArray());
        Intrinsics.checkNotNullParameter(reader, "reader");
        if (!lazySupport) {
            get_text();
        }
    }
}
