package com.lynx.tasm;

/* loaded from: classes20.dex */
public final class LynxUpdateMeta {
    public TemplateData updatedData;
    public TemplateData updatedGlobalProps;

    public TemplateData getUpdatedData() {
        return this.updatedData;
    }

    public TemplateData getUpdatedGlobalProps() {
        return this.updatedGlobalProps;
    }

    public static class Builder {
        public TemplateData updatedData;
        public TemplateData updatedGlobalProps;

        public LynxUpdateMeta build() {
            return new LynxUpdateMeta(this.updatedData, this.updatedGlobalProps);
        }

        public Builder setUpdatedData(TemplateData templateData) {
            this.updatedData = templateData;
            return this;
        }

        public Builder setUpdatedGlobalProps(TemplateData templateData) {
            this.updatedGlobalProps = templateData;
            return this;
        }
    }

    public LynxUpdateMeta(TemplateData templateData, TemplateData templateData2) {
        this.updatedData = templateData;
        this.updatedGlobalProps = templateData2;
    }
}
