package com.lynx.tasm;

import java.util.EnumSet;
import java.util.Map;

/* loaded from: classes26.dex */
public final class LynxLoadMeta {
    public byte[] binaryData;
    public TemplateBundle bundle;
    public TemplateData globalProps;
    public TemplateData initialData;
    public LynxLoadMode loadMode;
    public EnumSet<LynxLoadOption> loadOptions;
    public Map<String, String> lynxViewConfig;
    public String url;

    public TemplateData getGlobalProps() {
        return this.globalProps;
    }

    public TemplateData getInitialData() {
        return this.initialData;
    }

    public LynxLoadMode getLoadMode() {
        return this.loadMode;
    }

    public EnumSet<LynxLoadOption> getLoadOption() {
        return this.loadOptions;
    }

    public Map<String, String> getLynxViewConfig() {
        return this.lynxViewConfig;
    }

    public byte[] getTemplateBinary() {
        return this.binaryData;
    }

    public TemplateBundle getTemplateBundle() {
        return this.bundle;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean enableDumpElementTree() {
        return this.loadOptions.contains(LynxLoadOption.DUMP_ELEMENT);
    }

    public boolean enableProcessLayout() {
        return this.loadOptions.contains(LynxLoadOption.PROCESS_LAYOUT_WITHOUT_UI_FLUSH);
    }

    public boolean enableRecycleTemplateBundle() {
        return this.loadOptions.contains(LynxLoadOption.RECYCLE_TEMPLATE_BUNDLE);
    }

    public boolean isBinaryValid() {
        byte[] bArr = this.binaryData;
        if (bArr != null && bArr.length > 0) {
            return true;
        }
        return false;
    }

    public boolean isBundleValid() {
        TemplateBundle templateBundle = this.bundle;
        if (templateBundle != null && templateBundle.isValid()) {
            return true;
        }
        return false;
    }

    public static class Builder {
        public byte[] binaryData;
        public TemplateBundle bundle;
        public TemplateData globalProps;
        public TemplateData initialData;
        public LynxLoadMode loadMode;
        public EnumSet<LynxLoadOption> loadOptions = EnumSet.noneOf(LynxLoadOption.class);
        public Map<String, String> lynxViewConfig;
        public String url;

        public LynxLoadMeta build() {
            return new LynxLoadMeta(this.url, this.binaryData, this.bundle, this.initialData, this.globalProps, this.loadMode, this.loadOptions, this.lynxViewConfig);
        }

        public void setBinaryData(byte[] bArr) {
            this.binaryData = bArr;
        }

        public void setGlobalProps(TemplateData templateData) {
            this.globalProps = templateData;
        }

        public void setInitialData(TemplateData templateData) {
            this.initialData = templateData;
        }

        public void setLoadMode(LynxLoadMode lynxLoadMode) {
            this.loadMode = lynxLoadMode;
        }

        public void setLynxViewConfig(Map<String, String> map) {
            this.lynxViewConfig = map;
        }

        public void setTemplateBundle(TemplateBundle templateBundle) {
            this.bundle = templateBundle;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void addLoadOption(LynxLoadOption lynxLoadOption) {
            this.loadOptions.add(lynxLoadOption);
        }
    }

    public LynxLoadMeta(String str, byte[] bArr, TemplateBundle templateBundle, TemplateData templateData, TemplateData templateData2, LynxLoadMode lynxLoadMode, EnumSet<LynxLoadOption> enumSet, Map<String, String> map) {
        this.url = str;
        this.binaryData = bArr;
        this.bundle = templateBundle;
        this.initialData = templateData;
        this.globalProps = templateData2;
        this.loadMode = lynxLoadMode;
        this.loadOptions = enumSet;
        this.lynxViewConfig = map;
    }
}
